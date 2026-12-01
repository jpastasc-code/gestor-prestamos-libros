# Especificación técnica

> Actividad 4 (Iroko, 2026, cap. 3, sec. 3.4). Entradas: `docs/requirements.md` v1.3 y `docs/product-spec.md` v1.0. Proceso y revisión: `review/act-4-diseno.md`.
> **Versión:** 1.1 · **Estado:** RN-013 incorporada en la Actividad 9, pendiente de revisión del equipo. La versión 1.0 fue aprobada.

## 1. Tecnología
| Elemento | Decisión | DEC |
|---|---|---|
| Lenguaje | Java 17 | DEC-014 |
| Construcción | Maven. Código en `src/`, pruebas automatizadas en `tests/java/` (configurado en `pom.xml`) | DEC-001 |
| Pruebas | JUnit 5 (Jupiter) | DEC-001 |
| Persistencia | Un archivo JSON local (`datos/biblioteca.json`) leído y escrito con Gson | DEC-013 |
| Dependencias permitidas | **Solo** Gson y JUnit 5. Cualquier otra requiere una nueva DEC | DEC-013 |

## 2. Arquitectura
Arquitectura en **4 capas**. Cada capa solo usa la capa inferior (DEC-015).

```
consola        MenuConsola, LectorEntrada          <- entrada/salida con el bibliotecario
   |
servicio       CatalogoServicio, PrestamoServicio  <- reglas de negocio (RN) y validaciones
   |
persistencia   RepositorioBiblioteca (interfaz)    <- cargar y guardar
               RepositorioJson
   |
modelo         Libro, Ejemplar, Prestamo, EstadoEjemplar, Modalidad, DatosBiblioteca
```
Componentes transversales: `excepciones` (errores del sistema) y `Reloj` (fecha actual).

| Componente | Responsabilidad | No debe |
|---|---|---|
| `App` | Punto de entrada: crea los objetos, carga los datos (CU-009) y arranca el menú | Contener reglas de negocio |
| `MenuConsola` | Muestra menús y resultados, pide datos, captura excepciones y muestra sus mensajes | Validar reglas de negocio ni tocar el archivo |
| `LectorEntrada` | Lee líneas del teclado; convierte opciones numéricas y fechas DD/MM/AAAA | Decidir si un dato cumple una RN |
| `CatalogoServicio` | CU-001 a CU-005: libros, ejemplares, listado y búsqueda | Leer el teclado o imprimir |
| `PrestamoServicio` | CU-006 a CU-008: préstamos, devoluciones y consultas | Leer el teclado o imprimir |
| `RepositorioBiblioteca` | Interfaz: `cargar()` y `guardar(DatosBiblioteca)` | — |
| `RepositorioJson` | Implementa el repositorio con Gson y el archivo JSON (incluye el adaptador de `LocalDate`) | Aplicar reglas de negocio |
| `Reloj` | Interfaz con `LocalDate hoy()`. `RelojSistema` usa la fecha del equipo; en las pruebas se usa una fecha fija | — |

## 3. Estructura de carpetas
```
pom.xml
src/co/edu/unal/biblioteca/
    App.java
    consola/        MenuConsola.java, LectorEntrada.java
    servicio/       CatalogoServicio.java, PrestamoServicio.java, Reloj.java, RelojSistema.java
    persistencia/   RepositorioBiblioteca.java, RepositorioJson.java
    modelo/         Libro.java, Ejemplar.java, Prestamo.java, EstadoEjemplar.java,
                    Modalidad.java, DatosBiblioteca.java
    excepciones/    BibliotecaException.java, DatoInvalidoException.java,
                    NoEncontradoException.java, ReglaNegocioException.java,
                    PersistenciaException.java
tests/java/co/edu/unal/biblioteca/   (pruebas JUnit; se definen en las Act. 6 y 7)
datos/biblioteca.json                (se crea al ejecutar; no se versiona)
```

## 4. Modelo de datos
| Entidad | Atributo | Tipo | Restricción | Origen |
|---|---|---|---|---|
| **Libro** | id | String | Obligatorio, único, no modificable | RN-006, RN-007, RN-011 |
| | titulo | String | Obligatorio | RN-011 |
| | autor | String | Obligatorio | RN-011 |
| **Ejemplar** | codigo | String | Obligatorio, único en todo el sistema, no modificable | RN-006, RN-007 |
| | idLibro | String | Debe existir un Libro con ese id | RN-010 |
| | estado | EstadoEjemplar | `DISPONIBLE`, `PRESTADO` o `DADO_DE_BAJA` | RN-009 |
| | modalidad | Modalidad | `PRESTABLE` o `SOLO_CONSULTA` | RN-012 |
| **Prestamo** | codigoEjemplar | String | Debe existir el Ejemplar | RN-001 |
| | codigoEstudiante | String | Obligatorio | RN-011 |
| | nombreEstudiante | String | Obligatorio | RN-011 |
| | fechaPrestamo | LocalDate | = `reloj.hoy()` al registrar | RN-003 |
| | fechaPrevista | LocalDate | >= fechaPrestamo | RN-004 |
| | fechaDevolucion | LocalDate | `null` mientras está activo; = `reloj.hoy()` al devolver | RN-003 |

**Relaciones:** un Libro tiene 0..N Ejemplares (por `idLibro`); un Ejemplar tiene 0..N Préstamos en su historial y **como máximo 1 activo** (RN-001).

**Métodos de consulta en `Prestamo`:** `estaActivo()` = `fechaDevolucion == null`; `estaVencido(hoy)` = activo y `fechaPrevista` anterior a `hoy` (RN-005).

**Invariante:** un ejemplar está en `PRESTADO` **si y solo si** tiene un préstamo activo (DEC-016).

### Formato del archivo
`DatosBiblioteca` agrupa tres listas planas: `libros`, `ejemplares`, `prestamos`. Las referencias entre entidades se guardan por identificador.
```json
{
  "libros":     [ { "id": "L-01", "titulo": "Cien años de soledad", "autor": "Gabriel García Márquez" } ],
  "ejemplares": [ { "codigo": "E-001", "idLibro": "L-01", "estado": "PRESTADO", "modalidad": "PRESTABLE" } ],
  "prestamos":  [ { "codigoEjemplar": "E-001", "codigoEstudiante": "20231001", "nombreEstudiante": "Ana Ruiz",
                    "fechaPrestamo": "2026-11-28", "fechaPrevista": "2026-12-05", "fechaDevolucion": null } ]
}
```
- En el archivo, las fechas van en formato ISO (`AAAA-MM-DD`), con un adaptador de Gson para `LocalDate`. En consola se muestran como DD/MM/AAAA (RNF-006).
- El archivo se guarda en UTF-8, para conservar tildes y eñes.

## 5. Interfaces de los servicios
| Método | CU | Devuelve / lanza |
|---|---|---|
| `CatalogoServicio.registrarLibro(id, titulo, autor)` | CU-001 | `Libro` · DatoInvalido, ReglaNegocio (id repetido) |
| `CatalogoServicio.editarLibro(id, nuevoTitulo, nuevoAutor)` | CU-002 | `Libro` · NoEncontrado, DatoInvalido. Un parámetro `null` significa "no cambiar"; vacío se rechaza |
| `CatalogoServicio.registrarEjemplar(idLibro, codigo, modalidad)` | CU-003 | `Ejemplar` · NoEncontrado, DatoInvalido, ReglaNegocio (código repetido) |
| `CatalogoServicio.buscarEjemplar(codigo)` | CU-004, CU-006, CU-007 | `Ejemplar` · NoEncontrado |
| `CatalogoServicio.darDeBaja(codigo)` | CU-004 | `Ejemplar` · NoEncontrado, ReglaNegocio (prestado / ya dado de baja) |
| `CatalogoServicio.cambiarModalidad(codigo)` | CU-004 | `Ejemplar` · NoEncontrado, ReglaNegocio (prestado / dado de baja) |
| `CatalogoServicio.listarCatalogo()` | CU-005 | Libros ordenados por título, cada uno con sus ejemplares ordenados por código |
| `CatalogoServicio.buscarLibros(texto)` | CU-005 | Igual que el listado, filtrado · DatoInvalido (texto vacío) |
| `PrestamoServicio.verificarPrestable(codigo)` | CU-006 paso 2 | `Ejemplar` · NoEncontrado, ReglaNegocio (prestado / baja / solo consulta) |
| `PrestamoServicio.registrarPrestamo(codigo, codEst, nombreEst, fechaPrevista)` | CU-006 | `Prestamo` · las anteriores + DatoInvalido (estudiante vacío, fecha anterior a hoy) + ReglaNegocio (límite de préstamos activos) |
| `PrestamoServicio.buscarPrestamoActivo(codigo)` | CU-007 paso 2 | `Prestamo` · NoEncontrado, ReglaNegocio (sin préstamo activo) |
| `PrestamoServicio.registrarDevolucion(codigo)` | CU-007 | `Prestamo` cerrado · las anteriores |
| `PrestamoServicio.listarActivos()` | CU-008 | Préstamos activos por fecha prevista ascendente |
| `PrestamoServicio.listarVencidos()` | CU-008 | Igual, filtrando `estaVencido(reloj.hoy())` |

Los servicios devuelven datos y lanzan excepciones; nunca imprimen. Para mostrar el título junto al préstamo, `MenuConsola` lo consulta en `CatalogoServicio`.

## 6. Reglas de validación
| Regla | Dónde se valida | Cómo |
|---|---|---|
| RN-011 campos obligatorios | Servicios | `texto == null` o `texto.isBlank()` → DatoInvalido indicando el campo. Los textos se guardan con `trim()` |
| RN-006 unicidad | `CatalogoServicio` | Se busca el id o código antes de agregar. La comparación distingue mayúsculas (`L-01` es distinto de `l-01`) |
| RN-007 no modificable | Modelo | `id` y `codigo` son `final`, sin *setter* |
| RN-010 ejemplar con libro | `CatalogoServicio.registrarEjemplar` | El libro debe existir |
| RN-001, RN-002, RN-012 préstamo | `PrestamoServicio.verificarPrestable` | Estado `DISPONIBLE` y modalidad `PRESTABLE`; si no, ReglaNegocio con el motivo |
| RN-004 fecha prevista | `PrestamoServicio.registrarPrestamo` | `fechaPrevista.isBefore(reloj.hoy())` → DatoInvalido |
| RN-013 límite por estudiante | `PrestamoServicio.registrarPrestamo` | Después de validar los datos y antes de modificar el estado, cuenta en la lista los préstamos sin devolución con igual código de estudiante, comparado con `trim()` y distinguiendo mayúsculas. Con tres o más lanza `ReglaNegocioException`. DEC-018 conserva el formato JSON |
| RNF-006 formato de fecha | `LectorEntrada` | `DateTimeFormatter` `dd/MM/uuuu` con `ResolverStyle.STRICT` (rechaza 31/02/2026) → DatoInvalido |
| RN-008, RN-012 baja y modalidad | `CatalogoServicio` | Solo si el estado es `DISPONIBLE` |
| Opción de menú | `LectorEntrada` | Debe ser un número dentro de las opciones; si no, error y se repite el menú (RNF-004) |
| Búsqueda | `CatalogoServicio.buscarLibros` | `toLowerCase(Locale.ROOT)` + `contains` sobre título y autor. Sin normalizar tildes (supuesto S3 de la Act. 2) |

## 7. Manejo de errores
**Jerarquía** (todas son *unchecked* y heredan de `BibliotecaException`, que guarda el mensaje para el usuario):
| Excepción | Cuándo | Ejemplo de mensaje |
|---|---|---|
| `DatoInvalidoException` | Dato vacío, formato o valor inválido | "El título es obligatorio." · "Fecha inválida. Use DD/MM/AAAA." |
| `NoEncontradoException` | Libro o ejemplar inexistente | "No existe un ejemplar con código E-009." |
| `ReglaNegocioException` | Se incumple una RN | "El ejemplar E-001 ya está prestado." · "El ejemplar E-004 es de consulta en sala." |
| `PersistenciaException` | Falla al leer o escribir el archivo | "No se pudo guardar. La operación fue cancelada." |

**Política**
| Situación | Comportamiento | Requisito |
|---|---|---|
| Excepción de negocio o de dato | `MenuConsola` muestra el mensaje y vuelve al menú. No se modificó nada | RNF-004, RNF-005 |
| Error inesperado (`RuntimeException` no prevista) | `MenuConsola` muestra "Ocurrió un error inesperado" y vuelve al menú; la aplicación no se cierra | RNF-004 |
| Falla al **guardar** | El servicio **deshace** el cambio en memoria (DEC-017) y lanza `PersistenciaException` | RNF-007 |
| Archivo inexistente al iniciar | `cargar()` devuelve `DatosBiblioteca` vacío | RNF-002 |
| Archivo dañado al iniciar (JSON inválido o invariante incumplido) | `cargar()` lanza `PersistenciaException`; `App` muestra el mensaje y termina con código 1, **sin escribir** el archivo | RNF-003 |

**Escritura segura:** `guardar()` escribe primero en `biblioteca.json.tmp` y después lo reemplaza con `Files.move(..., REPLACE_EXISTING, ATOMIC_MOVE)`. Así, un fallo a mitad de la escritura no daña el archivo existente.

**Orden en cada operación que modifica datos:** validar → aplicar el cambio en memoria → `guardar()` → si falla, deshacer y relanzar → devolver el resultado.

## 8. Calidad
| Área | Decisión |
|---|---|
| Seguridad | No aplica autenticación (PER-001). Solo validación de entradas; el archivo es local |
| Rendimiento | Volumen esperado: cientos de libros. Búsquedas lineales sobre listas; no se usan índices |
| Confiabilidad | Escritura segura, verificación de consistencia al cargar y deshacer ante fallos de guardado |
| Comprobabilidad | `Reloj` y `RepositorioBiblioteca` son interfaces; en las pruebas se reemplazan por una fecha fija y un repositorio en memoria |

## 9. Relación componente - CU
| Componente | CU |
|---|---|
| `App`, `RepositorioJson` | CU-009 |
| `CatalogoServicio` | CU-001 a CU-005 |
| `PrestamoServicio` | CU-006 a CU-008 |
| `MenuConsola`, `LectorEntrada` | Todos |
| Modelo y excepciones | Todos |

## 10. Alternativas consideradas
| Tema | Elegida | Descartada | Motivo |
|---|---|---|---|
| Arquitectura | 4 capas | Todo en una clase `Main` | Las pruebas unitarias no dependen de la consola |
| Estado `PRESTADO` | Guardado en `Ejemplar` + invariante | Calculado a partir de los préstamos | Listado y validación más simples; la invariante se verifica al cargar |
| Fallo al guardar | Deshacer el cambio concreto | Copiar todos los datos antes de cada operación | Menos código y memoria para un volumen pequeño |
| Persistencia | Un JSON con tres listas | Tres CSV | Sin problemas con comas en los títulos; un solo archivo |
