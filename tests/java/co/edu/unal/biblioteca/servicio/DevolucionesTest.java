package co.edu.unal.biblioteca.servicio;

import static co.edu.unal.biblioteca.DatosPrueba.*;
import static co.edu.unal.biblioteca.modelo.EstadoEjemplar.*;
import static co.edu.unal.biblioteca.modelo.Modalidad.*;
import static org.junit.jupiter.api.Assertions.*;

import co.edu.unal.biblioteca.RepositorioPrueba;
import co.edu.unal.biblioteca.excepciones.*;
import co.edu.unal.biblioteca.modelo.*;
import co.edu.unal.biblioteca.persistencia.*;
import java.nio.file.*;
import java.time.LocalDate;
import java.util.*;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

class DevolucionesTest {
  DatosBiblioteca datos = f1();
  RepositorioPrueba repo = new RepositorioPrueba(datos);
  CatalogoServicio c = new CatalogoServicio(datos, repo);

  Libro l() {
    return datos.getLibros().get(0);
  }

  Ejemplar e(String id) {
    return c.buscarEjemplar(id);
  }

  PrestamoServicio p = new PrestamoServicio(datos, repo, () -> HOY, c);

  Prestamo prestar(String codigo, LocalDate fecha) {
    return p.registrarPrestamo(codigo, "20231004", "Sara Díaz", fecha);
  }

  @TempDir Path dir;

  @Test
  @DisplayName("TEST-040")
  void test040() throws Exception {
    var x = p.registrarDevolucion("E-002");
    assertEquals(HOY, x.getFechaDevolucion());
    assertEquals(DISPONIBLE, e("E-002").getEstado());
  }

  @Test
  @DisplayName("TEST-041")
  void test041() throws Exception {
    assertThrows(ReglaNegocioException.class, () -> p.registrarDevolucion("E-001"));
  }

  @Test
  @DisplayName("TEST-042")
  void test042() throws Exception {
    assertThrows(NoEncontradoException.class, () -> p.registrarDevolucion("E-999"));
  }

  @Test
  @DisplayName("TEST-043")
  void test043() throws Exception {
    p.registrarDevolucion("E-002");
    prestar("E-002", HOY);
    var h =
        datos.getPrestamos().stream().filter(x -> x.getCodigoEjemplar().equals("E-002")).toList();
    assertEquals(2, h.size());
    assertEquals(1, h.stream().filter(Prestamo::estaActivo).count());
  }

  @Test
  @DisplayName("TEST-072")
  void test072() throws Exception {
    repo.falla = true;
    assertThrows(PersistenciaException.class, () -> p.registrarDevolucion("E-002"));
    assertTrue(p.buscarPrestamoActivo("E-002").estaActivo());
    assertEquals(PRESTADO, e("E-002").getEstado());
  }

  @Test
  @DisplayName("TEST-077")
  void test077() throws Exception {
    Path ruta = dir.resolve("biblioteca.json");
    var r = new RepositorioJson(ruta);
    var x = r.cargar();
    var cat = new CatalogoServicio(x, r);
    cat.registrarLibro("L-01", "Libro", "Autor");
    cat.registrarEjemplar("L-01", "E-001", PRESTABLE);
    var servicio = new PrestamoServicio(x, r, () -> HOY, cat);
    servicio.registrarPrestamo("E-001", "ID", "Ana", HOY.plusDays(7));
    servicio.registrarDevolucion("E-001");
    var y = new RepositorioJson(ruta).cargar();
    assertEquals(DISPONIBLE, y.getEjemplares().get(0).getEstado());
    assertEquals(HOY, y.getPrestamos().get(0).getFechaDevolucion());
  }
}
