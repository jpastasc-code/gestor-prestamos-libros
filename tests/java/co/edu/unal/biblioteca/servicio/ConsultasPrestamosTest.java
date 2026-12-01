package co.edu.unal.biblioteca.servicio;

import static co.edu.unal.biblioteca.DatosPrueba.*;
import static co.edu.unal.biblioteca.modelo.EstadoEjemplar.*;
import static co.edu.unal.biblioteca.modelo.Modalidad.*;
import static org.junit.jupiter.api.Assertions.*;

import co.edu.unal.biblioteca.RepositorioPrueba;
import co.edu.unal.biblioteca.excepciones.*;
import co.edu.unal.biblioteca.modelo.*;
import java.time.LocalDate;
import java.util.*;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

class ConsultasPrestamosTest {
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

  @Test
  @DisplayName("TEST-044")
  void test044() throws Exception {
    assertEquals(
        List.of("E-002", "E-005"),
        p.listarActivos().stream().map(Prestamo::getCodigoEjemplar).toList());
  }

  @Test
  @DisplayName("TEST-045")
  void test045() throws Exception {
    p.registrarDevolucion("E-002");
    p.registrarDevolucion("E-005");
    assertTrue(p.listarActivos().isEmpty());
  }

  @Test
  @DisplayName("TEST-046")
  void test046() throws Exception {
    assertEquals(
        List.of("E-002"), p.listarVencidos().stream().map(Prestamo::getCodigoEjemplar).toList());
  }

  @Test
  @DisplayName("TEST-047")
  void test047() throws Exception {
    assertFalse(p.listarVencidos().stream().anyMatch(x -> x.getCodigoEjemplar().equals("E-005")));
  }

  @Test
  @DisplayName("TEST-048")
  void test048() throws Exception {
    assertFalse(p.listarVencidos().stream().anyMatch(x -> x.getCodigoEjemplar().equals("E-001")));
  }

  @Test
  @DisplayName("TEST-049")
  void test049() throws Exception {
    p.registrarDevolucion("E-002");
    assertTrue(p.listarVencidos().isEmpty());
  }
}
