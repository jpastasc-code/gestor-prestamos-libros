package co.edu.unal.biblioteca.consola;

import co.edu.unal.biblioteca.excepciones.DatoInvalidoException;
import java.time.LocalDate;
import java.time.format.*;
import java.util.Scanner;

public class LectorEntrada {
  private final Scanner scanner;
  private static final DateTimeFormatter FORMATO =
      DateTimeFormatter.ofPattern("dd/MM/uuuu").withResolverStyle(ResolverStyle.STRICT);

  public LectorEntrada(Scanner scanner) {
    this.scanner = scanner;
  }

  public boolean hayEntrada() {
    return scanner.hasNextLine();
  }

  public String leerTexto() {
    return scanner.nextLine();
  }

  public int leerOpcion(int min, int max) {
    try {
      int n = Integer.parseInt(leerTexto().trim());
      if (n >= min && n <= max) return n;
    } catch (NumberFormatException ignored) {
    }
    throw new DatoInvalidoException("Opción no válida.");
  }

  public LocalDate leerFecha() {
    try {
      return LocalDate.parse(leerTexto().trim(), FORMATO);
    } catch (DateTimeParseException e) {
      throw new DatoInvalidoException("Fecha inválida. Use DD/MM/AAAA.");
    }
  }

  public static String formatear(LocalDate fecha) {
    return fecha.format(FORMATO);
  }
}
