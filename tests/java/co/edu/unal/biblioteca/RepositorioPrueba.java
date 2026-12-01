package co.edu.unal.biblioteca;

import co.edu.unal.biblioteca.excepciones.PersistenciaException;
import co.edu.unal.biblioteca.modelo.DatosBiblioteca;
import co.edu.unal.biblioteca.persistencia.RepositorioBiblioteca;

public class RepositorioPrueba implements RepositorioBiblioteca {
  public int guardados;
  public boolean falla;
  private final DatosBiblioteca datos;

  public RepositorioPrueba(DatosBiblioteca datos) {
    this.datos = datos;
  }

  public DatosBiblioteca cargar() {
    return datos;
  }

  public void guardar(DatosBiblioteca datos) {
    if (falla) throw new PersistenciaException("Fallo simulado");
    guardados++;
  }
}
