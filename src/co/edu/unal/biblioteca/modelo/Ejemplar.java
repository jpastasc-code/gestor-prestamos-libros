package co.edu.unal.biblioteca.modelo;

public class Ejemplar {
  private final String codigo, idLibro;
  private EstadoEjemplar estado;
  private Modalidad modalidad;

  public Ejemplar(String codigo, String idLibro, EstadoEjemplar estado, Modalidad modalidad) {
    this.codigo = codigo;
    this.idLibro = idLibro;
    this.estado = estado;
    this.modalidad = modalidad;
  }

  public String getCodigo() {
    return codigo;
  }

  public String getIdLibro() {
    return idLibro;
  }

  public EstadoEjemplar getEstado() {
    return estado;
  }

  public Modalidad getModalidad() {
    return modalidad;
  }

  public void setEstado(EstadoEjemplar estado) {
    this.estado = estado;
  }

  public void setModalidad(Modalidad modalidad) {
    this.modalidad = modalidad;
  }
}
