package co.edu.unal.biblioteca.persistencia;

import static co.edu.unal.biblioteca.DatosPrueba.*;
import static org.junit.jupiter.api.Assertions.*;

import co.edu.unal.biblioteca.excepciones.*;
import co.edu.unal.biblioteca.modelo.*;
import java.nio.file.*;
import java.util.*;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

class RepositorioJsonTest {
  @TempDir Path dir;

  Path ruta() {
    return dir.resolve("biblioteca.json");
  }

  RepositorioJson repo() {
    return new RepositorioJson(ruta());
  }

  void rechazar(DatosBiblioteca x) throws Exception {
    repo().guardar(x);
    byte[] antes = Files.readAllBytes(ruta());
    assertThrows(PersistenciaException.class, () -> repo().cargar());
    assertArrayEquals(antes, Files.readAllBytes(ruta()));
  }

  @Test
  @DisplayName("TEST-059")
  void test059() throws Exception {
    var x = repo().cargar();
    assertTrue(x.getLibros().isEmpty());
    assertTrue(x.getEjemplares().isEmpty());
    assertTrue(x.getPrestamos().isEmpty());
    assertFalse(Files.exists(ruta()));
  }

  @Test
  @DisplayName("TEST-060")
  void test060() throws Exception {
    repo().guardar(f1());
    var x = repo().cargar();
    assertEquals(2, x.getLibros().size());
    assertEquals(5, x.getEjemplares().size());
    assertEquals(3, x.getPrestamos().size());
    assertEquals("Cien años de soledad", x.getLibros().get(0).getTitulo());
    assertEquals("Julio Cortázar", x.getLibros().get(1).getAutor());
    assertEquals(HOY, x.getPrestamos().get(1).getFechaPrevista());
    assertTrue(x.getPrestamos().get(0).estaActivo());
    assertEquals(EstadoEjemplar.PRESTADO, x.getEjemplares().get(1).getEstado());
  }

  @Test
  @DisplayName("TEST-061")
  void test061() throws Exception {
    repo().guardar(f1());
    String s = Files.readString(ruta(), java.nio.charset.StandardCharsets.UTF_8);
    assertTrue(s.contains("\"2026-11-30\""));
    assertTrue(s.contains("Cortázar"));
  }

  @Test
  @DisplayName("TEST-062")
  void test062() throws Exception {
    var x = f1();
    x.getPrestamos().remove(0);
    rechazar(x);
  }

  @Test
  @DisplayName("TEST-063")
  void test063() throws Exception {
    var x = f1();
    x.getEjemplares().get(1).setEstado(EstadoEjemplar.DISPONIBLE);
    rechazar(x);
  }

  @Test
  @DisplayName("TEST-064")
  void test064() throws Exception {
    Files.writeString(ruta(), "{libros: [");
    byte[] antes = Files.readAllBytes(ruta());
    assertThrows(PersistenciaException.class, () -> repo().cargar());
    assertArrayEquals(antes, Files.readAllBytes(ruta()));
  }

  @Test
  @DisplayName("TEST-065")
  void test065() throws Exception {
    var x = f1();
    x.getEjemplares().add(new Ejemplar("X", "NO", EstadoEjemplar.DISPONIBLE, Modalidad.PRESTABLE));
    rechazar(x);
  }

  @Test
  @DisplayName("TEST-073")
  void test073() throws Exception {
    repo().guardar(f1());
    byte[] antes = Files.readAllBytes(ruta());
    Files.createDirectory(dir.resolve("biblioteca.json.tmp"));
    assertThrows(PersistenciaException.class, () -> repo().guardar(new DatosBiblioteca()));
    assertArrayEquals(antes, Files.readAllBytes(ruta()));
  }
}
