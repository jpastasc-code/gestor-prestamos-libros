package co.edu.unal.biblioteca.servicio;

import co.edu.unal.biblioteca.excepciones.*;
import co.edu.unal.biblioteca.modelo.*;
import co.edu.unal.biblioteca.persistencia.RepositorioBiblioteca;
import java.util.*;

public class CatalogoServicio {
  private final DatosBiblioteca datos;
  private final RepositorioBiblioteca repo;

  public CatalogoServicio(DatosBiblioteca datos, RepositorioBiblioteca repo) {
    this.datos = datos;
    this.repo = repo;
  }

  private static String obligatorio(String valor, String campo) {
    if (valor == null || valor.isBlank())
      throw new DatoInvalidoException("El campo " + campo + " es obligatorio.");
    return valor.trim();
  }

  private Libro libro(String id) {
    return datos.getLibros().stream()
        .filter(l -> l.getId().equals(id == null ? null : id.trim()))
        .findFirst()
        .orElseThrow(() -> new NoEncontradoException("Libro no encontrado: " + id));
  }

  public Libro registrarLibro(String id, String titulo, String autor) {
    String clave = obligatorio(id, "identificador");
    titulo = obligatorio(titulo, "título");
    autor = obligatorio(autor, "autor");
    if (datos.getLibros().stream().anyMatch(l -> l.getId().equals(clave)))
      throw new ReglaNegocioException("Identificador ya registrado: " + clave);
    Libro l = new Libro(clave, titulo, autor);
    datos.getLibros().add(l);
    try {
      repo.guardar(datos);
    } catch (PersistenciaException e) {
      datos.getLibros().remove(l);
      throw e;
    }
    return l;
  }

  public Libro editarLibro(String id, String nuevoTitulo, String nuevoAutor) {
    Libro l = libro(id);
    String anteriorTitulo = l.getTitulo(), anteriorAutor = l.getAutor();
    String t = nuevoTitulo == null ? anteriorTitulo : obligatorio(nuevoTitulo, "título");
    String a = nuevoAutor == null ? anteriorAutor : obligatorio(nuevoAutor, "autor");
    l.setTitulo(t);
    l.setAutor(a);
    try {
      repo.guardar(datos);
    } catch (PersistenciaException e) {
      l.setTitulo(anteriorTitulo);
      l.setAutor(anteriorAutor);
      throw e;
    }
    return l;
  }
}
