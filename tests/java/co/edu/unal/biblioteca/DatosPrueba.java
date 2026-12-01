package co.edu.unal.biblioteca;

import co.edu.unal.biblioteca.modelo.*;
import java.time.LocalDate;
import java.util.*;

public final class DatosPrueba {

  public static final LocalDate HOY = LocalDate.of(2026, 12, 1);

  public static LocalDate d(String s) {
    return LocalDate.parse(s);
  }

  public static DatosBiblioteca f1() {
    DatosBiblioteca x = new DatosBiblioteca();
    x.getLibros()
        .addAll(
            List.of(
                new Libro("L-01", "Cien años de soledad", "Gabriel García Márquez"),
                new Libro("L-02", "Rayuela", "Julio Cortázar")));
    x.getEjemplares()
        .addAll(
            List.of(
                new Ejemplar("E-001", "L-01", EstadoEjemplar.DISPONIBLE, Modalidad.PRESTABLE),
                new Ejemplar("E-002", "L-01", EstadoEjemplar.PRESTADO, Modalidad.PRESTABLE),
                new Ejemplar("E-003", "L-01", EstadoEjemplar.DISPONIBLE, Modalidad.SOLO_CONSULTA),
                new Ejemplar("E-004", "L-02", EstadoEjemplar.DADO_DE_BAJA, Modalidad.PRESTABLE),
                new Ejemplar("E-005", "L-02", EstadoEjemplar.PRESTADO, Modalidad.PRESTABLE)));
    x.getPrestamos()
        .addAll(
            List.of(
                new Prestamo(
                    "E-002", "20231001", "Ana Ruiz", d("2026-11-20"), d("2026-11-30"), null),
                new Prestamo("E-005", "20231002", "Luis Pérez", d("2026-11-25"), HOY, null),
                new Prestamo(
                    "E-001",
                    "20231003",
                    "Marta Gil",
                    d("2026-11-01"),
                    d("2026-11-10"),
                    d("2026-11-15"))));
    return x;
  }
}
