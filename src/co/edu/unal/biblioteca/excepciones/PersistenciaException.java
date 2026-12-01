package co.edu.unal.biblioteca.excepciones;

public class PersistenciaException extends BibliotecaException {
  public PersistenciaException(String mensaje) {
    super(mensaje);
  }

  public PersistenciaException(String mensaje, Throwable causa) {
    super(mensaje, causa);
  }
}
