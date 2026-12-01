package co.edu.unal.biblioteca.servicio;

import co.edu.unal.biblioteca.excepciones.*;
import co.edu.unal.biblioteca.modelo.*;
import co.edu.unal.biblioteca.persistencia.RepositorioBiblioteca;
import java.time.LocalDate;
import java.util.*;

public class PrestamoServicio {
  private static final int MAX_PRESTAMOS_ACTIVOS = 3;

  private final DatosBiblioteca datos;
  private final RepositorioBiblioteca repo;
  private final Reloj reloj;
  private final CatalogoServicio catalogo;

  public PrestamoServicio(
      DatosBiblioteca datos, RepositorioBiblioteca repo, Reloj reloj, CatalogoServicio catalogo) {
    this.datos = datos;
    this.repo = repo;
    this.reloj = reloj;
    this.catalogo = catalogo;
  }

  public Ejemplar verificarPrestable(String codigo) {
    Ejemplar e = catalogo.buscarEjemplar(codigo);
    if (e.getEstado() == EstadoEjemplar.PRESTADO)
      throw new ReglaNegocioException("El ejemplar ya está prestado.");
    if (e.getEstado() == EstadoEjemplar.DADO_DE_BAJA)
      throw new ReglaNegocioException("El ejemplar está dado de baja.");
    if (e.getModalidad() == Modalidad.SOLO_CONSULTA)
      throw new ReglaNegocioException("El ejemplar es de consulta en sala.");
    return e;
  }

  private static String obligatorio(String s, String campo) {
    if (s == null || s.isBlank())
      throw new DatoInvalidoException("El campo " + campo + " es obligatorio.");
    return s.trim();
  }

  public Prestamo registrarPrestamo(
      String codigo, String codEst, String nombreEst, LocalDate fechaPrevista) {
    Ejemplar e = verificarPrestable(codigo);
    String c = obligatorio(codEst, "código del estudiante"),
        n = obligatorio(nombreEst, "nombre del estudiante");
    LocalDate hoy = reloj.hoy();
    if (fechaPrevista == null || fechaPrevista.isBefore(hoy))
      throw new DatoInvalidoException(
          "La fecha prevista no puede ser anterior a hoy ni estar vacía.");
    long activosDelEstudiante =
        datos.getPrestamos().stream()
            .filter(Prestamo::estaActivo)
            .filter(prestamo -> c.equals(prestamo.getCodigoEstudiante().trim()))
            .count();
    if (activosDelEstudiante >= MAX_PRESTAMOS_ACTIVOS) {
      throw new ReglaNegocioException("El estudiante alcanzó el límite de tres préstamos activos.");
    }
    Prestamo p = new Prestamo(e.getCodigo(), c, n, hoy, fechaPrevista, null);
    datos.getPrestamos().add(p);
    e.setEstado(EstadoEjemplar.PRESTADO);
    try {
      repo.guardar(datos);
    } catch (PersistenciaException ex) {
      datos.getPrestamos().remove(p);
      e.setEstado(EstadoEjemplar.DISPONIBLE);
      throw ex;
    }
    return p;
  }

  public Prestamo buscarPrestamoActivo(String codigo) {
    Ejemplar e = catalogo.buscarEjemplar(codigo);
    return datos.getPrestamos().stream()
        .filter(p -> p.getCodigoEjemplar().equals(e.getCodigo()) && p.estaActivo())
        .findFirst()
        .orElseThrow(() -> new ReglaNegocioException("El ejemplar no tiene un préstamo activo."));
  }

  public Prestamo registrarDevolucion(String codigo) {
    Prestamo p = buscarPrestamoActivo(codigo);
    Ejemplar e = catalogo.buscarEjemplar(codigo);
    p.setFechaDevolucion(reloj.hoy());
    e.setEstado(EstadoEjemplar.DISPONIBLE);
    try {
      repo.guardar(datos);
    } catch (PersistenciaException ex) {
      p.setFechaDevolucion(null);
      e.setEstado(EstadoEjemplar.PRESTADO);
      throw ex;
    }
    return p;
  }

  public List<Prestamo> listarActivos() {
    return datos.getPrestamos().stream()
        .filter(Prestamo::estaActivo)
        .sorted(Comparator.comparing(Prestamo::getFechaPrevista))
        .toList();
  }

  public List<Prestamo> listarVencidos() {
    LocalDate hoy = reloj.hoy();
    return listarActivos().stream().filter(p -> p.estaVencido(hoy)).toList();
  }
}
