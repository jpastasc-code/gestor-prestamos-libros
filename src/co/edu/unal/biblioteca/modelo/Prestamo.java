package co.edu.unal.biblioteca.modelo;

import java.time.LocalDate;

public class Prestamo {
  private final String codigoEjemplar, codigoEstudiante, nombreEstudiante;
  private final LocalDate fechaPrestamo, fechaPrevista;
  private LocalDate fechaDevolucion;

  public Prestamo(
      String codigoEjemplar,
      String codigoEstudiante,
      String nombreEstudiante,
      LocalDate fechaPrestamo,
      LocalDate fechaPrevista,
      LocalDate fechaDevolucion) {
    this.codigoEjemplar = codigoEjemplar;
    this.codigoEstudiante = codigoEstudiante;
    this.nombreEstudiante = nombreEstudiante;
    this.fechaPrestamo = fechaPrestamo;
    this.fechaPrevista = fechaPrevista;
    this.fechaDevolucion = fechaDevolucion;
  }

  public String getCodigoEjemplar() {
    return codigoEjemplar;
  }

  public String getCodigoEstudiante() {
    return codigoEstudiante;
  }

  public String getNombreEstudiante() {
    return nombreEstudiante;
  }

  public LocalDate getFechaPrestamo() {
    return fechaPrestamo;
  }

  public LocalDate getFechaPrevista() {
    return fechaPrevista;
  }

  public LocalDate getFechaDevolucion() {
    return fechaDevolucion;
  }

  public void setFechaDevolucion(LocalDate fecha) {
    fechaDevolucion = fecha;
  }

  public boolean estaActivo() {
    return fechaDevolucion == null;
  }

  public boolean estaVencido(LocalDate hoy) {
    return estaActivo() && fechaPrevista.isBefore(hoy);
  }
}
