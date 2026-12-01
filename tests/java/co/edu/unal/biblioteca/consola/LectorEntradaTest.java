package co.edu.unal.biblioteca.consola;

import static co.edu.unal.biblioteca.DatosPrueba.*;
import static org.junit.jupiter.api.Assertions.*;

import co.edu.unal.biblioteca.excepciones.*;
import co.edu.unal.biblioteca.modelo.*;
import java.util.*;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

class LectorEntradaTest {
  LectorEntrada lector(String s) {
    return new LectorEntrada(new Scanner(s + "\n"));
  }

  @Test
  @DisplayName("TEST-055")
  void test055() throws Exception {
    assertEquals(d("2026-12-05"), lector("05/12/2026").leerFecha());
  }

  @Test
  @DisplayName("TEST-056")
  void test056() throws Exception {
    for (String s : List.of("2026-12-05", "5/12", "31/02/2026", "abc", ""))
      assertTrue(
          assertThrows(DatoInvalidoException.class, () -> lector(s).leerFecha())
              .getMessage()
              .contains("DD/MM/AAAA"));
  }

  @Test
  @DisplayName("TEST-057")
  void test057() throws Exception {
    for (String s : List.of("9", "-1", "abc", ""))
      assertThrows(DatoInvalidoException.class, () -> lector(s).leerOpcion(0, 8));
    assertEquals(3, lector("3").leerOpcion(0, 8));
  }

  @Test
  @DisplayName("TEST-058")
  void test058() throws Exception {
    assertEquals("05/12/2026", LectorEntrada.formatear(d("2026-12-05")));
  }
}
