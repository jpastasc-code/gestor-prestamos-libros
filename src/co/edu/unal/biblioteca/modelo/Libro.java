package co.edu.unal.biblioteca.modelo;

public class Libro {
  private final String id;
  private String titulo, autor;

  public Libro(String id, String titulo, String autor) {
    this.id = id;
    this.titulo = titulo;
    this.autor = autor;
  }

  public String getId() {
    return id;
  }

  public String getTitulo() {
    return titulo;
  }

  public String getAutor() {
    return autor;
  }

  public void setTitulo(String titulo) {
    this.titulo = titulo;
  }

  public void setAutor(String autor) {
    this.autor = autor;
  }
}
