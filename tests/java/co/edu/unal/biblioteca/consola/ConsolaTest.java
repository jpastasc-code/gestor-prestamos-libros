package co.edu.unal.biblioteca.consola;

import static co.edu.unal.biblioteca.DatosPrueba.*;
import static co.edu.unal.biblioteca.modelo.EstadoEjemplar.*;
import static co.edu.unal.biblioteca.modelo.Modalidad.*;
import static org.junit.jupiter.api.Assertions.*;

import co.edu.unal.biblioteca.App;
import co.edu.unal.biblioteca.RepositorioPrueba;
import co.edu.unal.biblioteca.excepciones.*;
import co.edu.unal.biblioteca.modelo.*;
import co.edu.unal.biblioteca.persistencia.*;
import co.edu.unal.biblioteca.servicio.*;
import java.io.*;
import java.nio.file.*;
import java.util.*;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

class ConsolaTest {
  @TempDir Path dir;
  ByteArrayOutputStream out = new ByteArrayOutputStream();

  PrintStream salida() {
    return new PrintStream(out, true, java.nio.charset.StandardCharsets.UTF_8);
  }

  String texto() {
    return out.toString(java.nio.charset.StandardCharsets.UTF_8);
  }

  ByteArrayInputStream in(String s) {
    return new ByteArrayInputStream(s.getBytes(java.nio.charset.StandardCharsets.UTF_8));
  }

  void menu(DatosBiblioteca x, String s) {
    var r = new RepositorioPrueba(x);
    var c = new CatalogoServicio(x, r);
    new MenuConsola(
            c,
            new PrestamoServicio(x, r, () -> HOY, c),
            new LectorEntrada(new Scanner(s)),
            salida())
        .ejecutar();
  }

  @Test
  @DisplayName("TEST-066")
  void test066() throws Exception {
    Path ruta = dir.resolve("biblioteca.json");
    Files.writeString(ruta, "{libros: [");
    byte[] antes = Files.readAllBytes(ruta);
    assertEquals(1, App.ejecutar(ruta, in("0\n"), salida()));
    assertTrue(texto().contains("No se pudo cargar"));
    assertArrayEquals(antes, Files.readAllBytes(ruta));
  }

  @Test
  @DisplayName("TEST-074")
  void test074() throws Exception {
    menu(f1(), "abc\n99\n\n0\n");
    assertEquals(3, texto().split("Opción no válida", -1).length - 1);
    assertEquals(4, texto().split("0. Salir", -1).length - 1);
  }

  @Test
  @DisplayName("TEST-075")
  void test075() throws Exception {
    var x = f1();
    var r = new RepositorioPrueba(x);
    var c =
        new CatalogoServicio(x, r) {
          @Override
          public Libro registrarLibro(String id, String t, String a) {
            throw new IllegalStateException();
          }
        };
    new MenuConsola(
            c,
            new PrestamoServicio(x, r, () -> HOY, c),
            new LectorEntrada(new Scanner("1\nL-09\nX\nY\n0\n")),
            salida())
        .ejecutar();
    assertTrue(texto().contains("Ocurrió un error inesperado"));
    assertEquals(2, texto().split("0. Salir", -1).length - 1);
  }

  @Test
  @DisplayName("TEST-078")
  void test078() throws Exception {
    Path ruta = dir.resolve("biblioteca.json");
    assertEquals(0, App.ejecutar(ruta, in("5\n1\n0\n"), salida()));
    assertTrue(texto().contains("El catálogo está vacío"));
    assertFalse(Files.exists(ruta));
  }

  @Test
  @DisplayName("TEST-079")
  void test079() throws Exception {
    var x = new DatosBiblioteca();
    menu(x, "1\nL-01\nLibro\nAutor\n3\nL-01\nE-001\n1\n6\nE-001\nID\nAna\n08/12/2026\n8\n1\n0\n");
    String s = texto();
    for (String t :
        List.of(
            "Libro registrado",
            "Ejemplar registrado",
            "Préstamo registrado",
            "E-001 | Libro | ID | Ana | 01/12/2026 | 08/12/2026")) assertTrue(s.contains(t), t);
    assertEquals(1, x.getPrestamos().size());
  }

  @Test
  @DisplayName("TEST-080")
  void test080() throws Exception {
    var x = f1();
    menu(x, "6\nE-001\nID\nAna\n2026-12-08\n0\n");
    assertTrue(texto().contains("Fecha inválida. Use DD/MM/AAAA."));
    assertEquals(3, x.getPrestamos().size());
    assertEquals(DISPONIBLE, x.getEjemplares().get(0).getEstado());
  }

  @Test
  @DisplayName("TEST-081")
  void test081() throws Exception {
    menu(f1(), "5\n1\n0\n");
    String s = texto();
    for (String t :
        List.of(
            "L-01 | Cien años de soledad | Gabriel García Márquez | Disponibles para préstamo: 1",
            "L-02 | Rayuela | Julio Cortázar | Disponibles para préstamo: 0",
            "E-001 | Disponible | Prestable",
            "E-002 | Prestado | Prestable",
            "E-003 | Disponible | Solo consulta",
            "E-004 | Dado de baja | Prestable",
            "E-005 | Prestado | Prestable")) assertTrue(s.contains(t), t);
  }

  @Test
  @DisplayName("TEST-087 · La consola informa el límite y vuelve al menú")
  void test087() {
    var datos = new DatosBiblioteca();
    var repo = new RepositorioPrueba(datos);
    var catalogo = new CatalogoServicio(datos, repo);
    var prestamos = new PrestamoServicio(datos, repo, () -> HOY, catalogo);
    catalogo.registrarLibro("L-01", "Rayuela", "Julio Cortázar");
    for (String codigo : List.of("E-01", "E-02", "E-03", "E-04")) {
      catalogo.registrarEjemplar("L-01", codigo, PRESTABLE);
    }
    for (String codigo : List.of("E-01", "E-02", "E-03")) {
      prestamos.registrarPrestamo(codigo, "ID-01", "Ana", HOY);
    }

    menu(datos, "6\nE-04\nID-01\nAna\n01/12/2026\n8\n1\n0\n");

    String salida = texto();
    int rechazo = salida.indexOf("límite de tres préstamos activos");
    assertTrue(rechazo >= 0);
    assertTrue(salida.indexOf("0. Salir", rechazo) > rechazo);
    assertTrue(salida.contains("E-01 | Rayuela | ID-01 | Ana"));
    assertTrue(salida.contains("E-02 | Rayuela | ID-01 | Ana"));
    assertTrue(salida.contains("E-03 | Rayuela | ID-01 | Ana"));
    assertFalse(salida.contains("E-04 | Rayuela"));
    assertEquals(3, prestamos.listarActivos().size());
  }
}
