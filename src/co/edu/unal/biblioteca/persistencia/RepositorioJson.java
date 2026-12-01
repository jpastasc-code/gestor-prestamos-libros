package co.edu.unal.biblioteca.persistencia;

import co.edu.unal.biblioteca.excepciones.PersistenciaException;
import co.edu.unal.biblioteca.modelo.*;
import com.google.gson.*;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.*;
import java.time.LocalDate;
import java.util.*;

public class RepositorioJson implements RepositorioBiblioteca {
  private final Path ruta;
  private final Gson gson =
      new GsonBuilder()
          .setStrictness(Strictness.STRICT)
          .serializeNulls()
          .setPrettyPrinting()
          .registerTypeAdapter(
              LocalDate.class,
              (JsonSerializer<LocalDate>) (fecha, tipo, ctx) -> new JsonPrimitive(fecha.toString()))
          .registerTypeAdapter(
              LocalDate.class,
              (JsonDeserializer<LocalDate>)
                  (json, tipo, ctx) -> LocalDate.parse(json.getAsString()))
          .create();

  public RepositorioJson(Path ruta) {
    this.ruta = ruta.toAbsolutePath();
  }

  public DatosBiblioteca cargar() {
    try {
      if (Files.notExists(ruta)) return new DatosBiblioteca();
      String texto = Files.readString(ruta, StandardCharsets.UTF_8);
      JsonObject objeto = gson.fromJson(texto, JsonObject.class);
      if (objeto == null
          || !objeto.has("libros")
          || !objeto.has("ejemplares")
          || !objeto.has("prestamos")) throw new IllegalArgumentException("Estructura incompleta");
      DatosBiblioteca datos = gson.fromJson(objeto, DatosBiblioteca.class);
      verificar(datos);
      return datos;
    } catch (IOException | RuntimeException e) {
      throw new PersistenciaException(
          "No se pudo cargar el archivo de datos; está dañado o no se puede leer.", e);
    }
  }

  public void guardar(DatosBiblioteca datos) {
    Path tmp = ruta.resolveSibling(ruta.getFileName() + ".tmp");
    boolean creado = false;
    try {
      Files.createDirectories(ruta.getParent());
      Files.createFile(tmp);
      creado = true;
      Files.writeString(tmp, gson.toJson(datos), StandardCharsets.UTF_8);
      Files.move(tmp, ruta, StandardCopyOption.REPLACE_EXISTING, StandardCopyOption.ATOMIC_MOVE);
      creado = false;
    } catch (IOException | RuntimeException e) {
      if (creado)
        try {
          Files.deleteIfExists(tmp);
        } catch (IOException ignored) {
        }
      throw new PersistenciaException("No se pudo guardar. La operación fue cancelada.", e);
    }
  }

  private static boolean valido(String s) {
    return s != null && !s.isBlank();
  }

  private static void exigir(boolean ok) {
    if (!ok) throw new IllegalArgumentException("Datos inconsistentes");
  }

  private static void verificar(DatosBiblioteca d) {
    exigir(
        d != null
            && d.getLibros() != null
            && d.getEjemplares() != null
            && d.getPrestamos() != null);
    Set<String> libros = new HashSet<>();
    Map<String, Ejemplar> ejemplares = new HashMap<>();
    Map<String, Integer> activos = new HashMap<>();
    for (Libro l : d.getLibros())
      exigir(
          l != null
              && valido(l.getId())
              && valido(l.getTitulo())
              && valido(l.getAutor())
              && libros.add(l.getId()));
    for (Ejemplar e : d.getEjemplares())
      exigir(
          e != null
              && valido(e.getCodigo())
              && libros.contains(e.getIdLibro())
              && e.getEstado() != null
              && e.getModalidad() != null
              && ejemplares.putIfAbsent(e.getCodigo(), e) == null);
    for (Prestamo p : d.getPrestamos()) {
      exigir(
          p != null
              && ejemplares.containsKey(p.getCodigoEjemplar())
              && valido(p.getCodigoEstudiante())
              && valido(p.getNombreEstudiante())
              && p.getFechaPrestamo() != null
              && p.getFechaPrevista() != null
              && !p.getFechaPrevista().isBefore(p.getFechaPrestamo()));
      if (p.estaActivo()) exigir(activos.merge(p.getCodigoEjemplar(), 1, Integer::sum) == 1);
    }
    for (Ejemplar e : ejemplares.values())
      exigir(
          (e.getEstado() == EstadoEjemplar.PRESTADO) == activos.containsKey(e.getCodigo())
              && (e.getEstado() != EstadoEjemplar.PRESTADO
                  || e.getModalidad() == Modalidad.PRESTABLE));
  }
}
