package co.edu.unal.biblioteca.excepciones;

public class NoEncontradoException extends BibliotecaException {
  public NoEncontradoException(String mensaje) {
    super(mensaje);
  }

  public NoEncontradoException(String mensaje, Throwable causa) {
    super(mensaje, causa);
  }
}
