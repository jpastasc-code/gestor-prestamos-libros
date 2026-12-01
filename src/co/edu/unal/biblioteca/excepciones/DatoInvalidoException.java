package co.edu.unal.biblioteca.excepciones;

public class DatoInvalidoException extends BibliotecaException {
  public DatoInvalidoException(String mensaje) {
    super(mensaje);
  }

  public DatoInvalidoException(String mensaje, Throwable causa) {
    super(mensaje, causa);
  }
}
