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

class ConsultasCatalogoTest {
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
  @DisplayName("TEST-025")
  void test025() throws Exception {
    c.registrarLibro("L-03", "Aura", "Carlos Fuentes");
    assertEquals(
        List.of("Aura", "Cien años de soledad", "Rayuela"),
        c.listarCatalogo().stream().map(v -> v.libro().getTitulo()).toList());
    assertEquals(
        List.of("E-001", "E-002", "E-003"),
        c.listarCatalogo().get(1).ejemplares().stream().map(Ejemplar::getCodigo).toList());
  }

  @Test
  @DisplayName("TEST-026")
  void test026() throws Exception {
    assertEquals(1, c.listarCatalogo().get(0).disponibles());
    assertEquals(0, c.listarCatalogo().get(1).disponibles());
  }

  @Test
  @DisplayName("TEST-027")
  void test027() throws Exception {
    assertTrue(new CatalogoServicio(new DatosBiblioteca(), repo).listarCatalogo().isEmpty());
  }

  @Test
  @DisplayName("TEST-028")
  void test028() throws Exception {
    assertEquals(
        List.of("L-01"), c.buscarLibros("SOLEDAD").stream().map(v -> v.libro().getId()).toList());
  }

  @Test
  @DisplayName("TEST-029")
  void test029() throws Exception {
    assertEquals(
        List.of("L-02"), c.buscarLibros("cortázar").stream().map(v -> v.libro().getId()).toList());
  }

  @Test
  @DisplayName("TEST-030")
  void test030() throws Exception {
    assertTrue(c.buscarLibros("Quijote").isEmpty());
  }

  @Test
  @DisplayName("TEST-031")
  void test031() throws Exception {
    assertThrows(DatoInvalidoException.class, () -> c.buscarLibros("  "));
  }
}
