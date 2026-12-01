package co.edu.unal.biblioteca.servicio;

import static co.edu.unal.biblioteca.DatosPrueba.*;
import static co.edu.unal.biblioteca.modelo.EstadoEjemplar.*;
import static co.edu.unal.biblioteca.modelo.Modalidad.*;
import static org.junit.jupiter.api.Assertions.*;

import co.edu.unal.biblioteca.RepositorioPrueba;
import co.edu.unal.biblioteca.excepciones.*;
import co.edu.unal.biblioteca.modelo.*;
import java.util.*;
import java.util.stream.Stream;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

class LibrosTest {
  DatosBiblioteca datos = f1();
  RepositorioPrueba repo = new RepositorioPrueba(datos);
  CatalogoServicio c = new CatalogoServicio(datos, repo);

  Libro l() {
    return datos.getLibros().get(0);
  }

  @Test
  @DisplayName("TEST-001")
  void test001() throws Exception {
    DatosBiblioteca x = new DatosBiblioteca();
    var r = new RepositorioPrueba(x);
    var l =
        new CatalogoServicio(x, r)
            .registrarLibro("L-01", "Cien años de soledad", "Gabriel García Márquez");
    assertEquals("L-01", l.getId());
    assertEquals(1, x.getLibros().size());
    assertEquals(1, r.guardados);
  }

  @Test
  @DisplayName("TEST-002")
  void test002() throws Exception {
    var ex =
        assertThrows(ReglaNegocioException.class, () -> c.registrarLibro("L-01", "Otro", "Otro"));
    assertTrue(ex.getMessage().toLowerCase().contains("identificador"));
    assertEquals(2, datos.getLibros().size());
    assertEquals(0, repo.guardados);
  }

  @Test
  @DisplayName("TEST-003")
  void test003() throws Exception {
    assertEquals("l-01", c.registrarLibro("l-01", "Otro", "Otro").getId());
  }

  @ParameterizedTest(name = "{displayName} [{index}] {0}")
  @MethodSource("camposObligatorios")
  @DisplayName("TEST-004")
  void test004(String campo, String id, String titulo, String autor) {
    DatosBiblioteca vacio = new DatosBiblioteca();
    RepositorioPrueba repositorio = new RepositorioPrueba(vacio);
    CatalogoServicio servicio = new CatalogoServicio(vacio, repositorio);
    var error =
        assertThrows(DatoInvalidoException.class, () -> servicio.registrarLibro(id, titulo, autor));
    assertTrue(error.getMessage().contains(campo));
    assertTrue(vacio.getLibros().isEmpty());
    assertEquals(0, repositorio.guardados);
  }

  static Stream<Arguments> camposObligatorios() {
    return Stream.of("", "   ", null)
        .flatMap(
            valor ->
                Stream.of(
                    Arguments.of("identificador", valor, "Título", "Autor"),
                    Arguments.of("título", "L-09", valor, "Autor"),
                    Arguments.of("autor", "L-09", "Título", valor)));
  }

  @Test
  @DisplayName("TEST-005")
  void test005() throws Exception {
    var l = c.registrarLibro(" L-09 ", " Rayuela ", " Julio Cortázar ");
    assertEquals("L-09", l.getId());
    assertEquals("Rayuela", l.getTitulo());
    assertEquals("Julio Cortázar", l.getAutor());
  }

  @Test
  @DisplayName("TEST-006")
  void test006() throws Exception {
    c.editarLibro("L-01", "Cien años de soledad (ed. 2017)", null);
    assertEquals("Cien años de soledad (ed. 2017)", l().getTitulo());
    assertEquals("Gabriel García Márquez", l().getAutor());
    assertEquals(1, repo.guardados);
  }

  @Test
  @DisplayName("TEST-007")
  void test007() throws Exception {
    c.editarLibro("L-01", null, "G. García Márquez");
    assertEquals("Cien años de soledad", l().getTitulo());
    assertEquals("G. García Márquez", l().getAutor());
  }

  @Test
  @DisplayName("TEST-008")
  void test008() throws Exception {
    assertThrows(NoEncontradoException.class, () -> c.editarLibro("L-99", "X", "Y"));
  }

  @Test
  @DisplayName("TEST-009")
  void test009() throws Exception {
    assertThrows(DatoInvalidoException.class, () -> c.editarLibro("L-01", "   ", "Y"));
    assertEquals("Cien años de soledad", l().getTitulo());
    assertEquals("Gabriel García Márquez", l().getAutor());
  }

  @Test
  @DisplayName("TEST-067")
  void test067() throws Exception {
    repo.falla = true;
    assertThrows(
        PersistenciaException.class, () -> c.registrarLibro("L-09", "Aura", "Carlos Fuentes"));
    assertEquals(2, datos.getLibros().size());
  }

  @Test
  @DisplayName("TEST-068")
  void test068() throws Exception {
    repo.falla = true;
    assertThrows(PersistenciaException.class, () -> c.editarLibro("L-01", "Nuevo", null));
    assertEquals("Cien años de soledad", l().getTitulo());
  }
}
