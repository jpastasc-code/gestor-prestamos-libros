package co.edu.unal.biblioteca.modelo;

import static co.edu.unal.biblioteca.DatosPrueba.*;
import static org.junit.jupiter.api.Assertions.*;

import java.util.*;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

class ModeloTest {

  @Test
  @DisplayName("TEST-010")
  void test010() throws Exception {
    assertTrue(
        java.lang.reflect.Modifier.isFinal(Libro.class.getDeclaredField("id").getModifiers()));
    assertTrue(
        java.lang.reflect.Modifier.isFinal(
            Ejemplar.class.getDeclaredField("codigo").getModifiers()));
    assertFalse(Arrays.stream(Libro.class.getMethods()).anyMatch(m -> m.getName().equals("setId")));
    assertFalse(
        Arrays.stream(Ejemplar.class.getMethods()).anyMatch(m -> m.getName().equals("setCodigo")));
  }

  @Test
  @DisplayName("TEST-050")
  void test050() throws Exception {
    assertTrue(f1().getPrestamos().get(0).estaVencido(HOY));
  }

  @Test
  @DisplayName("TEST-051")
  void test051() throws Exception {
    assertFalse(f1().getPrestamos().get(1).estaVencido(HOY));
  }

  @Test
  @DisplayName("TEST-052")
  void test052() throws Exception {
    Prestamo p = f1().getPrestamos().get(2);
    assertFalse(p.estaActivo());
    assertFalse(p.estaVencido(HOY));
  }

  @Test
  @DisplayName("TEST-053")
  void test053() throws Exception {
    assertArrayEquals(
        new String[] {"DISPONIBLE", "PRESTADO", "DADO_DE_BAJA"},
        Arrays.stream(EstadoEjemplar.values()).map(Enum::name).toArray(String[]::new));
    assertArrayEquals(
        new String[] {"PRESTABLE", "SOLO_CONSULTA"},
        Arrays.stream(Modalidad.values()).map(Enum::name).toArray(String[]::new));
  }
}
