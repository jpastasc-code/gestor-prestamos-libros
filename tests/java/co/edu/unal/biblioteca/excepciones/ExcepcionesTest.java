package co.edu.unal.biblioteca.excepciones;

import static org.junit.jupiter.api.Assertions.*;

import co.edu.unal.biblioteca.modelo.*;
import java.time.LocalDate;
import java.util.*;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

class ExcepcionesTest {

  @Test
  @DisplayName("TEST-054")
  void test054() throws Exception {
    var e = new ReglaNegocioException("El ejemplar E-001 ya está prestado.");
    assertInstanceOf(BibliotecaException.class, e);
    assertInstanceOf(RuntimeException.class, e);
    assertEquals("El ejemplar E-001 ya está prestado.", e.getMessage());
    assertEquals(LocalDate.now(), new co.edu.unal.biblioteca.servicio.RelojSistema().hoy());
  }
}
