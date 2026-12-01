package co.edu.unal.biblioteca.servicio;

import static co.edu.unal.biblioteca.DatosPrueba.*;
import static co.edu.unal.biblioteca.modelo.EstadoEjemplar.*;
import static co.edu.unal.biblioteca.modelo.Modalidad.*;
import static org.junit.jupiter.api.Assertions.*;

import co.edu.unal.biblioteca.RepositorioPrueba;
import co.edu.unal.biblioteca.excepciones.*;
import co.edu.unal.biblioteca.modelo.*;
import java.util.*;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

class EjemplaresTest {
  DatosBiblioteca datos = f1();
  RepositorioPrueba repo = new RepositorioPrueba(datos);
  CatalogoServicio c = new CatalogoServicio(datos, repo);

  Libro l() {
    return datos.getLibros().get(0);
  }

  Ejemplar e(String id) {
    return c.buscarEjemplar(id);
  }

  @Test
  @DisplayName("TEST-011")
  void test011() throws Exception {
    var e = c.registrarEjemplar("L-02", "E-010", PRESTABLE);
    assertEquals("L-02", e.getIdLibro());
    assertEquals(DISPONIBLE, e.getEstado());
    assertEquals(PRESTABLE, e.getModalidad());
  }

  @Test
  @DisplayName("TEST-012")
  void test012() throws Exception {
    var e = c.registrarEjemplar("L-02", "E-011", SOLO_CONSULTA);
    assertEquals(DISPONIBLE, e.getEstado());
    assertEquals(SOLO_CONSULTA, e.getModalidad());
  }

  @Test
  @DisplayName("TEST-013")
  void test013() throws Exception {
    assertThrows(
        NoEncontradoException.class, () -> c.registrarEjemplar("L-99", "E-012", PRESTABLE));
    assertEquals(5, datos.getEjemplares().size());
  }

  @Test
  @DisplayName("TEST-014")
  void test014() throws Exception {
    assertThrows(
        ReglaNegocioException.class, () -> c.registrarEjemplar("L-02", "E-001", PRESTABLE));
  }

  @Test
  @DisplayName("TEST-015")
  void test015() throws Exception {
    for (String s : List.of("", "  "))
      assertThrows(DatoInvalidoException.class, () -> c.registrarEjemplar("L-02", s, PRESTABLE));
  }

  @Test
  @DisplayName("TEST-016")
  void test016() throws Exception {
    assertThrows(DatoInvalidoException.class, () -> c.registrarEjemplar("L-02", "E-010", null));
  }

  @Test
  @DisplayName("TEST-017")
  void test017() throws Exception {
    assertEquals(DADO_DE_BAJA, c.darDeBaja("E-001").getEstado());
    assertEquals(3, datos.getPrestamos().size());
    assertFalse(datos.getPrestamos().get(2).estaActivo());
  }

  @Test
  @DisplayName("TEST-018")
  void test018() throws Exception {
    assertThrows(ReglaNegocioException.class, () -> c.darDeBaja("E-002"));
    assertEquals(PRESTADO, e("E-002").getEstado());
  }

  @Test
  @DisplayName("TEST-019")
  void test019() throws Exception {
    assertThrows(ReglaNegocioException.class, () -> c.darDeBaja("E-004"));
  }

  @Test
  @DisplayName("TEST-020")
  void test020() throws Exception {
    assertThrows(NoEncontradoException.class, () -> c.darDeBaja("E-999"));
  }

  @Test
  @DisplayName("TEST-021")
  void test021() throws Exception {
    assertEquals(SOLO_CONSULTA, c.cambiarModalidad("E-001").getModalidad());
    assertEquals(PRESTABLE, c.cambiarModalidad("E-003").getModalidad());
  }

  @Test
  @DisplayName("TEST-022")
  void test022() throws Exception {
    assertThrows(ReglaNegocioException.class, () -> c.cambiarModalidad("E-002"));
    assertEquals(PRESTABLE, e("E-002").getModalidad());
  }

  @Test
  @DisplayName("TEST-023")
  void test023() throws Exception {
    assertThrows(ReglaNegocioException.class, () -> c.cambiarModalidad("E-004"));
  }

  @Test
  @DisplayName("TEST-024")
  void test024() throws Exception {
    assertThrows(NoEncontradoException.class, () -> c.cambiarModalidad("E-999"));
  }

  @Test
  @DisplayName("TEST-069")
  void test069() throws Exception {
    repo.falla = true;
    assertThrows(
        PersistenciaException.class, () -> c.registrarEjemplar("L-02", "E-010", PRESTABLE));
    assertThrows(NoEncontradoException.class, () -> e("E-010"));
  }

  @Test
  @DisplayName("TEST-070")
  void test070() throws Exception {
    repo.falla = true;
    assertThrows(PersistenciaException.class, () -> c.darDeBaja("E-001"));
    assertThrows(PersistenciaException.class, () -> c.cambiarModalidad("E-001"));
    assertEquals(DISPONIBLE, e("E-001").getEstado());
    assertEquals(PRESTABLE, e("E-001").getModalidad());
  }
}
