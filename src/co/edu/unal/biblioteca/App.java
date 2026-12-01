package co.edu.unal.biblioteca;

import co.edu.unal.biblioteca.consola.*;
import co.edu.unal.biblioteca.excepciones.PersistenciaException;
import co.edu.unal.biblioteca.modelo.*;
import co.edu.unal.biblioteca.persistencia.*;
import co.edu.unal.biblioteca.servicio.*;
import java.io.*;
import java.nio.charset.StandardCharsets;
import java.nio.file.Path;
import java.util.Scanner;

public class App {
  public static void main(String[] args) {
    System.exit(ejecutar(Path.of("datos/biblioteca.json"), System.in, System.out));
  }

  public static int ejecutar(Path rutaDatos, InputStream entrada, PrintStream salida) {
    RepositorioBiblioteca repo = new RepositorioJson(rutaDatos);
    DatosBiblioteca datos;
    try {
      datos = repo.cargar();
    } catch (PersistenciaException e) {
      salida.println(e.getMessage());
      return 1;
    }
    CatalogoServicio catalogo = new CatalogoServicio(datos, repo);
    PrestamoServicio prestamos = new PrestamoServicio(datos, repo, new RelojSistema(), catalogo);
    Console consola = entrada == System.in ? System.console() : null;
    var codificacion = consola == null ? StandardCharsets.UTF_8 : consola.charset();
    new MenuConsola(
            catalogo, prestamos, new LectorEntrada(new Scanner(entrada, codificacion)), salida)
        .ejecutar();
    return 0;
  }
}
