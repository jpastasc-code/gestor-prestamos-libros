package co.edu.unal.biblioteca.servicio;

import static co.edu.unal.biblioteca.DatosPrueba.HOY;
import static co.edu.unal.biblioteca.modelo.EstadoEjemplar.DISPONIBLE;
import static co.edu.unal.biblioteca.modelo.EstadoEjemplar.PRESTADO;
import static co.edu.unal.biblioteca.modelo.Modalidad.PRESTABLE;
import static org.junit.jupiter.api.Assertions.*;

import co.edu.unal.biblioteca.RepositorioPrueba;
import co.edu.unal.biblioteca.excepciones.ReglaNegocioException;
import co.edu.unal.biblioteca.modelo.DatosBiblioteca;
import co.edu.unal.biblioteca.modelo.Prestamo;
import co.edu.unal.biblioteca.persistencia.RepositorioJson;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

class LimitePrestamosTest {
  private static final String ESTUDIANTE = "20231004";
  private static final String NOMBRE = "Sara Díaz";
  private final DatosBiblioteca datos = new DatosBiblioteca();
  private final RepositorioPrueba repositorio = new RepositorioPrueba(datos);
  private final CatalogoServicio catalogo = new CatalogoServicio(datos, repositorio);
  private final PrestamoServicio prestamos =
      new PrestamoServicio(datos, repositorio, () -> HOY, catalogo);

  LimitePrestamosTest() {
    catalogo.registrarLibro("L-01", "Rayuela", "Julio Cortázar");
    for (String codigo : List.of("E-01", "E-02", "E-03", "E-04", "E-05")) {
      catalogo.registrarEjemplar("L-01", codigo, PRESTABLE);
    }
  }

  private void prestar(String codigo) {
    prestamos.registrarPrestamo(codigo, ESTUDIANTE, NOMBRE, HOY);
  }

  private void prepararTresActivos() {
    prestar("E-01");
    prestar("E-02");
    prestar("E-03");
  }

  @Test
  @DisplayName("TEST-082 · Permite el tercer préstamo e ignora los devueltos")
  void test082() {
    prepararTresActivos();
    prestamos.registrarDevolucion("E-01");
    int guardadosAntes = repositorio.guardados;

    prestar("E-04");

    assertEquals(3, prestamos.listarActivos().size());
    assertEquals(4, datos.getPrestamos().size());
    assertEquals(PRESTADO, catalogo.buscarEjemplar("E-04").getEstado());
    assertEquals(guardadosAntes + 1, repositorio.guardados);
  }

  @Test
  @DisplayName("TEST-083 · Rechaza el cuarto préstamo si uno de los tres activos está vencido")
  void test083() {
    PrestamoServicio servicioAnterior =
        new PrestamoServicio(datos, repositorio, () -> HOY.minusDays(1), catalogo);
    servicioAnterior.registrarPrestamo("E-01", ESTUDIANTE, NOMBRE, HOY.minusDays(1));
    prestar("E-02");
    prestar("E-03");
    int guardadosAntes = repositorio.guardados;

    var error =
        assertThrows(
            ReglaNegocioException.class,
            () ->
                prestamos.registrarPrestamo(
                    "E-04", " " + ESTUDIANTE + " ", "Nombre distinto", HOY));

    assertTrue(error.getMessage().contains("límite de tres préstamos activos"));
    assertEquals(1, prestamos.listarVencidos().size());
    assertEquals(3, datos.getPrestamos().size());
    assertEquals(DISPONIBLE, catalogo.buscarEjemplar("E-04").getEstado());
    assertEquals(guardadosAntes, repositorio.guardados);
  }

  @Test
  @DisplayName("TEST-084 · Distingue dos estudiantes con el mismo nombre")
  void test084() {
    prepararTresActivos();

    var prestamo = prestamos.registrarPrestamo("E-04", "20231005", NOMBRE, HOY);

    assertEquals("20231005", prestamo.getCodigoEstudiante());
    assertEquals(4, prestamos.listarActivos().size());
  }

  @Test
  @DisplayName("TEST-085 · Una devolución registrada vuelve a permitir el préstamo")
  void test085() {
    prepararTresActivos();
    assertThrows(ReglaNegocioException.class, () -> prestar("E-04"));

    var devuelto = prestamos.registrarDevolucion("E-02");
    prestar("E-04");

    assertEquals(HOY, devuelto.getFechaDevolucion());
    assertEquals(3, prestamos.listarActivos().size());
    assertEquals(DISPONIBLE, catalogo.buscarEjemplar("E-02").getEstado());
    assertEquals(PRESTADO, catalogo.buscarEjemplar("E-04").getEstado());
  }

  @Test
  @DisplayName("TEST-086 · Conserva los préstamos anteriores al límite")
  void test086(@TempDir Path directorio) throws Exception {
    for (String codigo : List.of("E-01", "E-02", "E-03", "E-04")) {
      catalogo.buscarEjemplar(codigo).setEstado(PRESTADO);
      datos.getPrestamos().add(new Prestamo(codigo, ESTUDIANTE, NOMBRE, HOY, HOY, null));
    }
    Path ruta = directorio.resolve("biblioteca.json");
    var repositorioJson = new RepositorioJson(ruta);
    repositorioJson.guardar(datos);
    byte[] original = Files.readAllBytes(ruta);

    var recargados = new RepositorioJson(ruta).cargar();
    var catalogoRecargado = new CatalogoServicio(recargados, repositorioJson);
    var servicioRecargado =
        new PrestamoServicio(recargados, repositorioJson, () -> HOY, catalogoRecargado);

    assertEquals(4, servicioRecargado.listarActivos().size());
    assertThrows(
        ReglaNegocioException.class,
        () -> servicioRecargado.registrarPrestamo("E-05", ESTUDIANTE, NOMBRE, HOY));
    assertArrayEquals(original, Files.readAllBytes(ruta));
    assertEquals(DISPONIBLE, catalogoRecargado.buscarEjemplar("E-05").getEstado());
    servicioRecargado.registrarDevolucion("E-01");
    assertEquals(
        3,
        new RepositorioJson(ruta)
            .cargar().getPrestamos().stream().filter(Prestamo::estaActivo).count());
  }
}
