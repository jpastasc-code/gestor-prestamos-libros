package co.edu.unal.biblioteca.excepciones;

public class ReglaNegocioException extends BibliotecaException {
  public ReglaNegocioException(String mensaje) {
    super(mensaje);
  }

  public ReglaNegocioException(String mensaje, Throwable causa) {
    super(mensaje, causa);
  }
}
