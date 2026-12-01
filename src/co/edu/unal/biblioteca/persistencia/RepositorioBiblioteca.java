package co.edu.unal.biblioteca.persistencia;

import co.edu.unal.biblioteca.modelo.DatosBiblioteca;

public interface RepositorioBiblioteca {
  DatosBiblioteca cargar();

  void guardar(DatosBiblioteca datos);
}
