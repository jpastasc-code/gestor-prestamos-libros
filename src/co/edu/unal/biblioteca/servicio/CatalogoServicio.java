package co.edu.unal.biblioteca.servicio;

import co.edu.unal.biblioteca.excepciones.*;
import co.edu.unal.biblioteca.modelo.*;
import co.edu.unal.biblioteca.persistencia.RepositorioBiblioteca;
import java.util.*;

public class CatalogoServicio {
  private final DatosBiblioteca datos;
  private final RepositorioBiblioteca repo;

  public CatalogoServicio(DatosBiblioteca datos, RepositorioBiblioteca repo) {
    this.datos = datos;
    this.repo = repo;
  }

  private static String obligatorio(String valor, String campo) {
    if (valor == null || valor.isBlank())
      throw new DatoInvalidoException("El campo " + campo + " es obligatorio.");
    return valor.trim();
  }

  private Libro libro(String id) {
    return datos.getLibros().stream()
        .filter(l -> l.getId().equals(id == null ? null : id.trim()))
        .findFirst()
        .orElseThrow(() -> new NoEncontradoException("Libro no encontrado: " + id));
  }

  public Libro registrarLibro(String id, String titulo, String autor) {
    String clave = obligatorio(id, "identificador");
    titulo = obligatorio(titulo, "título");
    autor = obligatorio(autor, "autor");
    if (datos.getLibros().stream().anyMatch(l -> l.getId().equals(clave)))
      throw new ReglaNegocioException("Identificador ya registrado: " + clave);
    Libro l = new Libro(clave, titulo, autor);
    datos.getLibros().add(l);
    try {
      repo.guardar(datos);
    } catch (PersistenciaException e) {
      datos.getLibros().remove(l);
      throw e;
    }
    return l;
  }

  public Libro editarLibro(String id, String nuevoTitulo, String nuevoAutor) {
    Libro l = libro(id);
    String anteriorTitulo = l.getTitulo(), anteriorAutor = l.getAutor();
    String t = nuevoTitulo == null ? anteriorTitulo : obligatorio(nuevoTitulo, "título");
    String a = nuevoAutor == null ? anteriorAutor : obligatorio(nuevoAutor, "autor");
    l.setTitulo(t);
    l.setAutor(a);
    try {
      repo.guardar(datos);
    } catch (PersistenciaException e) {
      l.setTitulo(anteriorTitulo);
      l.setAutor(anteriorAutor);
      throw e;
    }
    return l;
  }

  public Ejemplar registrarEjemplar(String idLibro, String codigo, Modalidad modalidad) {
    Libro l = libro(idLibro);
    String clave = obligatorio(codigo, "código de ejemplar");
    if (modalidad == null) throw new DatoInvalidoException("Modalidad no válida.");
    if (datos.getEjemplares().stream().anyMatch(e -> e.getCodigo().equals(clave)))
      throw new ReglaNegocioException("Código ya registrado: " + clave);
    Ejemplar e = new Ejemplar(clave, l.getId(), EstadoEjemplar.DISPONIBLE, modalidad);
    datos.getEjemplares().add(e);
    try {
      repo.guardar(datos);
    } catch (PersistenciaException ex) {
      datos.getEjemplares().remove(e);
      throw ex;
    }
    return e;
  }

  public Ejemplar buscarEjemplar(String codigo) {
    return datos.getEjemplares().stream()
        .filter(e -> e.getCodigo().equals(codigo == null ? null : codigo.trim()))
        .findFirst()
        .orElseThrow(() -> new NoEncontradoException("Ejemplar no encontrado: " + codigo));
  }

  private void disponible(Ejemplar e) {
    if (e.getEstado() == EstadoEjemplar.PRESTADO)
      throw new ReglaNegocioException("El ejemplar tiene un préstamo activo.");
    if (e.getEstado() == EstadoEjemplar.DADO_DE_BAJA)
      throw new ReglaNegocioException("El ejemplar está dado de baja.");
  }

  public Ejemplar darDeBaja(String codigo) {
    Ejemplar e = buscarEjemplar(codigo);
    disponible(e);
    e.setEstado(EstadoEjemplar.DADO_DE_BAJA);
    try {
      repo.guardar(datos);
    } catch (PersistenciaException ex) {
      e.setEstado(EstadoEjemplar.DISPONIBLE);
      throw ex;
    }
    return e;
  }

  public Ejemplar cambiarModalidad(String codigo) {
    Ejemplar e = buscarEjemplar(codigo);
    disponible(e);
    Modalidad anterior = e.getModalidad();
    e.setModalidad(anterior == Modalidad.PRESTABLE ? Modalidad.SOLO_CONSULTA : Modalidad.PRESTABLE);
    try {
      repo.guardar(datos);
    } catch (PersistenciaException ex) {
      e.setModalidad(anterior);
      throw ex;
    }
    return e;
  }

  public record VistaLibro(Libro libro, List<Ejemplar> ejemplares, long disponibles) {}

  public List<VistaLibro> listarCatalogo() {
    return datos.getLibros().stream()
        .sorted(Comparator.comparing(Libro::getTitulo, String.CASE_INSENSITIVE_ORDER))
        .map(
            l -> {
              List<Ejemplar> es =
                  datos.getEjemplares().stream()
                      .filter(e -> e.getIdLibro().equals(l.getId()))
                      .sorted(Comparator.comparing(Ejemplar::getCodigo))
                      .toList();
              return new VistaLibro(
                  l,
                  es,
                  es.stream()
                      .filter(
                          e ->
                              e.getEstado() == EstadoEjemplar.DISPONIBLE
                                  && e.getModalidad() == Modalidad.PRESTABLE)
                      .count());
            })
        .toList();
  }

  public List<VistaLibro> buscarLibros(String texto) {
    String t = obligatorio(texto, "búsqueda").toLowerCase(Locale.ROOT);
    return listarCatalogo().stream()
        .filter(
            v ->
                v.libro().getTitulo().toLowerCase(Locale.ROOT).contains(t)
                    || v.libro().getAutor().toLowerCase(Locale.ROOT).contains(t))
        .toList();
  }
}
