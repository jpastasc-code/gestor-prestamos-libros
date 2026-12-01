package co.edu.unal.biblioteca.modelo;

import java.util.*;

public class DatosBiblioteca {
  private List<Libro> libros = new ArrayList<>();
  private List<Ejemplar> ejemplares = new ArrayList<>();
  private List<Prestamo> prestamos = new ArrayList<>();

  public List<Libro> getLibros() {
    return libros;
  }

  public List<Ejemplar> getEjemplares() {
    return ejemplares;
  }

  public List<Prestamo> getPrestamos() {
    return prestamos;
  }
}
