package co.edu.unal.biblioteca.servicio;

import java.time.LocalDate;

public class RelojSistema implements Reloj {
  public LocalDate hoy() {
    return LocalDate.now();
  }
}
