package co.edu.unal.biblioteca.consola;

import co.edu.unal.biblioteca.excepciones.*;
import co.edu.unal.biblioteca.modelo.*;
import co.edu.unal.biblioteca.servicio.*;
import java.io.PrintStream;
import java.util.*;

public class MenuConsola {
  private final CatalogoServicio catalogo;
  private final PrestamoServicio prestamos;
  private final LectorEntrada entrada;
  private final PrintStream salida;

  public MenuConsola(
      CatalogoServicio catalogo,
      PrestamoServicio prestamos,
      LectorEntrada entrada,
      PrintStream salida) {
    this.catalogo = catalogo;
    this.prestamos = prestamos;
    this.entrada = entrada;
    this.salida = salida;
  }

  private String pedir(String mensaje) {
    salida.println(mensaje);
    return entrada.leerTexto();
  }

  private int opcion(String mensaje, int min, int max) {
    salida.println(mensaje);
    return entrada.leerOpcion(min, max);
  }

  private Libro libro(String id) {
    return catalogo.listarCatalogo().stream()
        .map(CatalogoServicio.VistaLibro::libro)
        .filter(l -> l.getId().equals(id.trim()))
        .findFirst()
        .orElseThrow(() -> new NoEncontradoException("Libro no encontrado: " + id));
  }

  private void confirmar(String mensaje) {
    salida.println(mensaje);
  }

  public void ejecutar() {
    while (true) {
      salida.println(
          "\n"
              + "1. Registrar libro\n"
              + "2. Editar libro\n"
              + "3. Registrar ejemplar\n"
              + "4. Dar de baja / cambiar modalidad de ejemplar\n"
              + "5. Consultar catálogo\n"
              + "6. Registrar préstamo\n"
              + "7. Registrar devolución\n"
              + "8. Consultar préstamos\n"
              + "0. Salir");
      if (!entrada.hayEntrada()) return;
      try {
        switch (entrada.leerOpcion(0, 8)) {
          case 0:
            return;
          case 1:
            catalogo.registrarLibro(pedir("Identificador:"), pedir("Título:"), pedir("Autor:"));
            confirmar("Libro registrado.");
            break;
          case 2:
            {
              String id = pedir("Identificador:");
              Libro l = libro(id);
              salida.println(l.getTitulo() + " | " + l.getAutor());
              int a = opcion("1. Título  2. Autor  3. Ambos", 1, 3);
              catalogo.editarLibro(
                  id,
                  a == 1 || a == 3 ? pedir("Nuevo título:") : null,
                  a == 2 || a == 3 ? pedir("Nuevo autor:") : null);
              confirmar("Libro editado.");
              break;
            }
          case 3:
            {
              String id = pedir("Identificador del libro:");
              salida.println(libro(id).getTitulo());
              String codigo = pedir("Código del ejemplar:");
              Modalidad m = leerModalidad();
              catalogo.registrarEjemplar(id, codigo, m);
              confirmar("Ejemplar registrado.");
              break;
            }
          case 4:
            {
              String c = pedir("Código del ejemplar:");
              Ejemplar e = catalogo.buscarEjemplar(c);
              salida.println(
                  libro(e.getIdLibro()).getTitulo() + " | " + estado(e) + " | " + modalidad(e));
              if (e.getEstado() == EstadoEjemplar.PRESTADO)
                throw new ReglaNegocioException("El ejemplar tiene un préstamo activo.");
              if (e.getEstado() == EstadoEjemplar.DADO_DE_BAJA)
                throw new ReglaNegocioException("El ejemplar está dado de baja.");
              if (opcion("1. Dar de baja  2. Cambiar modalidad", 1, 2) == 1) {
                catalogo.darDeBaja(c);
                confirmar("Ejemplar dado de baja.");
              } else {
                catalogo.cambiarModalidad(c);
                confirmar("Modalidad cambiada.");
              }
              break;
            }
          case 5:
            {
              int a = opcion("1. Listar todo  2. Buscar", 1, 2);
              List<CatalogoServicio.VistaLibro> vs =
                  a == 1
                      ? catalogo.listarCatalogo()
                      : catalogo.buscarLibros(pedir("Texto de búsqueda:"));
              if (vs.isEmpty())
                salida.println(a == 1 ? "El catálogo está vacío" : "Sin resultados");
              for (var v : vs) {
                Libro l = v.libro();
                salida.printf(
                    "%s | %s | %s | Disponibles para préstamo: %d%n",
                    l.getId(), l.getTitulo(), l.getAutor(), v.disponibles());
                for (Ejemplar e : v.ejemplares())
                  salida.println("  " + e.getCodigo() + " | " + estado(e) + " | " + modalidad(e));
              }
              break;
            }
          case 6:
            {
              String c = pedir("Código del ejemplar:");
              Ejemplar e = prestamos.verificarPrestable(c);
              salida.println(libro(e.getIdLibro()).getTitulo());
              String cod = pedir("Código del estudiante:"), nom = pedir("Nombre del estudiante:");
              salida.println("Fecha prevista (DD/MM/AAAA):");
              prestamos.registrarPrestamo(c, cod, nom, entrada.leerFecha());
              confirmar("Préstamo registrado.");
              break;
            }
          case 7:
            {
              String c = pedir("Código del ejemplar:");
              mostrar(prestamos.buscarPrestamoActivo(c));
              prestamos.registrarDevolucion(c);
              confirmar("Devolución registrada.");
              break;
            }
          case 8:
            {
              int a = opcion("1. Activos  2. Vencidos", 1, 2);
              List<Prestamo> ps = a == 1 ? prestamos.listarActivos() : prestamos.listarVencidos();
              if (ps.isEmpty())
                salida.println(a == 1 ? "No hay préstamos activos" : "No hay préstamos vencidos");
              ps.forEach(this::mostrar);
              break;
            }
        }
      } catch (BibliotecaException e) {
        salida.println(e.getMessage());
      } catch (NoSuchElementException e) {
        if (!entrada.hayEntrada()) return;
        salida.println("Ocurrió un error inesperado");
      } catch (RuntimeException e) {
        salida.println("Ocurrió un error inesperado");
      }
    }
  }

  private Modalidad leerModalidad() {
    try {
      return opcion("1. Prestable  2. Solo consulta", 1, 2) == 1
          ? Modalidad.PRESTABLE
          : Modalidad.SOLO_CONSULTA;
    } catch (DatoInvalidoException e) {
      throw new DatoInvalidoException("Modalidad no válida.", e);
    }
  }

  private String estado(Ejemplar e) {
    return switch (e.getEstado()) {
      case DISPONIBLE -> "Disponible";
      case PRESTADO -> "Prestado";
      case DADO_DE_BAJA -> "Dado de baja";
    };
  }

  private String modalidad(Ejemplar e) {
    return e.getModalidad() == Modalidad.PRESTABLE ? "Prestable" : "Solo consulta";
  }

  private void mostrar(Prestamo p) {
    salida.printf(
        "%s | %s | %s | %s | %s | %s%n",
        p.getCodigoEjemplar(),
        libro(catalogo.buscarEjemplar(p.getCodigoEjemplar()).getIdLibro()).getTitulo(),
        p.getCodigoEstudiante(),
        p.getNombreEstudiante(),
        LectorEntrada.formatear(p.getFechaPrestamo()),
        LectorEntrada.formatear(p.getFechaPrevista()));
  }
}
