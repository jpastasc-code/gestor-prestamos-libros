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

class RegistroPrestamosTest {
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
  @DisplayName("TEST-032")
  void test032() throws Exception {
    var x = prestar("E-001", d("2026-12-08"));
    assertTrue(x.estaActivo());
    assertEquals(HOY, x.getFechaPrestamo());
    assertEquals(d("2026-12-08"), x.getFechaPrevista());
    assertEquals(PRESTADO, e("E-001").getEstado());
  }

  @Test
  @DisplayName("TEST-033")
  void test033() throws Exception {
    assertThrows(ReglaNegocioException.class, () -> prestar("E-002", HOY));
    assertEquals(
        1,
        datos.getPrestamos().stream()
            .filter(x -> x.estaActivo() && x.getCodigoEjemplar().equals("E-002"))
            .count());
  }

  @Test
  @DisplayName("TEST-034")
  void test034() throws Exception {
    assertThrows(ReglaNegocioException.class, () -> prestar("E-004", HOY));
  }

  @Test
  @DisplayName("TEST-035")
  void test035() throws Exception {
    assertThrows(NoEncontradoException.class, () -> prestar("E-999", HOY));
  }

  @Test
  @DisplayName("TEST-036")
  void test036() throws Exception {
    assertThrows(DatoInvalidoException.class, () -> prestar("E-001", HOY.minusDays(1)));
    assertEquals(DISPONIBLE, e("E-001").getEstado());
  }

  @Test
  @DisplayName("TEST-037")
  void test037() throws Exception {
    assertEquals(HOY, prestar("E-001", HOY).getFechaPrevista());
  }

  @Test
  @DisplayName("TEST-038")
  void test038() throws Exception {
    assertThrows(ReglaNegocioException.class, () -> prestar("E-003", HOY));
  }

  @Test
  @DisplayName("TEST-039")
  void test039() throws Exception {
    for (String s : List.of("", "  ")) {
      assertTrue(
          assertThrows(
                  DatoInvalidoException.class, () -> p.registrarPrestamo("E-001", s, "Sara", HOY))
              .getMessage()
              .contains("código"));
      assertTrue(
          assertThrows(
                  DatoInvalidoException.class, () -> p.registrarPrestamo("E-001", "ID", s, HOY))
              .getMessage()
              .contains("nombre"));
    }
    assertEquals(DISPONIBLE, e("E-001").getEstado());
  }

  @Test
  @DisplayName("TEST-071")
  void test071() throws Exception {
    repo.falla = true;
    assertThrows(PersistenciaException.class, () -> prestar("E-001", HOY));
    assertEquals(3, datos.getPrestamos().size());
    assertEquals(DISPONIBLE, e("E-001").getEstado());
  }

  @Test
  @DisplayName("TEST-076")
  void test076() throws Exception {
    Path ruta = dir.resolve("biblioteca.json");
    var r = new RepositorioJson(ruta);
    var x = r.cargar();
    var cat = new CatalogoServicio(x, r);
    cat.registrarLibro("L-01", "Libro", "Autor");
    cat.registrarEjemplar("L-01", "E-001", PRESTABLE);
    new PrestamoServicio(x, r, () -> HOY, cat)
        .registrarPrestamo("E-001", "ID", "Ana", HOY.plusDays(7));
    var y = new RepositorioJson(ruta).cargar();
    assertEquals("L-01", y.getLibros().get(0).getId());
    assertEquals(PRESTADO, y.getEjemplares().get(0).getEstado());
    assertTrue(y.getPrestamos().get(0).estaActivo());
    assertEquals(HOY, y.getPrestamos().get(0).getFechaPrestamo());
    assertEquals(HOY.plusDays(7), y.getPrestamos().get(0).getFechaPrevista());
  }
}
