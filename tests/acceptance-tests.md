# Pruebas de aceptación

> Actividad 6 (Iroko, 2026, cap. 3, sec. 3.6). Entradas: `docs/requirements.md` v1.3, `docs/product-spec.md` v1.0 y `tasks/`. Datos de partida y convenciones: `tests/test-plan.md`.

Una o más pruebas por criterio de aceptación. Se automatizan con JUnit sobre los servicios, con reloj fijo y repositorio en memoria.

## HU-001 · Registrar libro

| ID | Requisito | Tarea | Condiciones iniciales | Entradas | Resultado esperado |
|---|---|---|---|---|---|
| TEST-001 | HU-001-CA1, RN-006 | TASK-005 | Catálogo vacío | `registrarLibro("L-01", "Cien años de soledad", "Gabriel García Márquez")` | Devuelve el libro; el catálogo tiene 1 libro; el repositorio recibió 1 llamada a `guardar` |
| TEST-002 | HU-001-CA2, RN-006 | TASK-005 | F1 | `registrarLibro("L-01", "Otro", "Otro")` | `ReglaNegocioException` que menciona que el identificador ya existe; el catálogo no cambia |
| TEST-003 | RN-006 | TASK-005 | F1 | `registrarLibro("l-01", "Otro", "Otro")` | Se registra: los identificadores distinguen mayúsculas (D6 de la Act. 4) |
| TEST-004 | HU-001-CA3, RN-011 | TASK-005 | Catálogo vacío | Id, título o autor = `""`, `"   "` o `null` (9 combinaciones, una por prueba parametrizada) | `DatoInvalidoException` que nombra el campo; el catálogo sigue vacío; no se llama a `guardar` |
| TEST-005 | RN-011 | TASK-005 | Catálogo vacío | `registrarLibro(" L-09 ", " Rayuela ", " Julio Cortázar ")` | Se guarda como `L-09`, `Rayuela`, `Julio Cortázar` (sin espacios al inicio ni al final) |

## HU-002 · Editar libro

| ID | Requisito | Tarea | Condiciones iniciales | Entradas | Resultado esperado |
|---|---|---|---|---|---|
| TEST-006 | HU-002-CA1 | TASK-005 | F1 | `editarLibro("L-01", "Cien años de soledad (ed. 2017)", null)` | El título cambia y el autor se conserva; se llamó a `guardar` |
| TEST-007 | HU-002-CA1 | TASK-005 | F1 | `editarLibro("L-01", null, "G. García Márquez")` | El autor cambia y el título se conserva |
| TEST-008 | HU-002-CA2 | TASK-005 | F1 | `editarLibro("L-99", "X", "Y")` | `NoEncontradoException` |
| TEST-009 | HU-002-CA3 | TASK-005 | F1 | `editarLibro("L-01", "   ", "Y")` | `DatoInvalidoException`; L-01 conserva título y autor originales |
| TEST-010 | HU-002-CA4, RN-007 | TASK-002 | — | Revisión de la clase `Libro` | No existe un método para cambiar `id` (prueba con reflexión: el campo es `final`) |

## HU-003 · Registrar ejemplar

| ID | Requisito | Tarea | Condiciones iniciales | Entradas | Resultado esperado |
|---|---|---|---|---|---|
| TEST-011 | HU-003-CA1, RN-010 | TASK-006 | F1 | `registrarEjemplar("L-02", "E-010", PRESTABLE)` | Ejemplar E-010 del libro L-02, *Disponible* y *Prestable* |
| TEST-012 | HU-003-CA1, RN-012 | TASK-006 | F1 | `registrarEjemplar("L-02", "E-011", SOLO_CONSULTA)` | Ejemplar E-011 *Disponible* y de *Solo consulta* |
| TEST-013 | HU-003-CA2, RN-010 | TASK-006 | F1 | `registrarEjemplar("L-99", "E-012", PRESTABLE)` | `NoEncontradoException`; no se crea el ejemplar |
| TEST-014 | HU-003-CA3, RN-006 | TASK-006 | F1 | `registrarEjemplar("L-02", "E-001", PRESTABLE)` (E-001 es de L-01) | `ReglaNegocioException`: el código ya existe |
| TEST-015 | HU-003-CA4, RN-011 | TASK-006 | F1 | Código `""` o `"  "` | `DatoInvalidoException` |
| TEST-016 | HU-003-CA5, RN-012 | TASK-006 | F1 | Modalidad `null` | `DatoInvalidoException` |

## HU-004 · Dar de baja ejemplar

| ID | Requisito | Tarea | Condiciones iniciales | Entradas | Resultado esperado |
|---|---|---|---|---|---|
| TEST-017 | HU-004-CA1, RN-008 | TASK-006 | F1 | `darDeBaja("E-001")` (*Disponible*) | E-001 queda *Dado de baja*; conserva su préstamo devuelto en el historial |
| TEST-018 | HU-004-CA2, RN-008 | TASK-006 | F1 | `darDeBaja("E-002")` (*Prestado*) | `ReglaNegocioException`: tiene un préstamo activo; sigue *Prestado* |
| TEST-019 | HU-004-CA3, RN-008 | TASK-006 | F1 | `darDeBaja("E-004")` (*Dado de baja*) | `ReglaNegocioException` |
| TEST-020 | HU-004-CA4 | TASK-006 | F1 | `darDeBaja("E-999")` | `NoEncontradoException` |

## HU-011 · Cambiar modalidad de un ejemplar

| ID | Requisito | Tarea | Condiciones iniciales | Entradas | Resultado esperado |
|---|---|---|---|---|---|
| TEST-021 | HU-011-CA1, RN-012 | TASK-006 | F1 | `cambiarModalidad("E-001")` y luego `cambiarModalidad("E-003")` | E-001 pasa a *Solo consulta*; E-003 pasa a *Prestable* |
| TEST-022 | HU-011-CA2, RN-012 | TASK-006 | F1 | `cambiarModalidad("E-002")` (*Prestado*) | `ReglaNegocioException`; la modalidad no cambia |
| TEST-023 | HU-011-CA3 | TASK-006 | F1 | `cambiarModalidad("E-004")` (*Dado de baja*) | `ReglaNegocioException` |
| TEST-024 | HU-011-CA4 | TASK-006 | F1 | `cambiarModalidad("E-999")` | `NoEncontradoException` |

## HU-005 · Listar catálogo

| ID | Requisito | Tarea | Condiciones iniciales | Entradas | Resultado esperado |
|---|---|---|---|---|---|
| TEST-025 | HU-005-CA1, DEC-012 | TASK-007 | F1 + libro L-03 «Aura» sin ejemplares | `listarCatalogo()` | Orden por título: «Aura», «Cien años de soledad», «Rayuela». Ejemplares de L-01 en orden E-001, E-002, E-003 |
| TEST-026 | HU-005-CA1, RN-002 | TASK-007 | F1 | `listarCatalogo()` | Disponibles para préstamo: L-01 = 1 (solo E-001; E-003 es de consulta y E-002 está prestado); L-02 = 0 |
| TEST-027 | HU-005-CA2 | TASK-007 | Catálogo vacío | `listarCatalogo()` | Lista vacía |

## HU-006 · Buscar libros

| ID | Requisito | Tarea | Condiciones iniciales | Entradas | Resultado esperado |
|---|---|---|---|---|---|
| TEST-028 | HU-006-CA1 | TASK-007 | F1 | `buscarLibros("SOLEDAD")` | Devuelve solo L-01 (coincide el título sin importar mayúsculas) |
| TEST-029 | HU-006-CA1 | TASK-007 | F1 | `buscarLibros("cortázar")` | Devuelve solo L-02 (coincide el autor) |
| TEST-030 | HU-006-CA2 | TASK-007 | F1 | `buscarLibros("Quijote")` | Lista vacía |
| TEST-031 | HU-006-CA3 | TASK-007 | F1 | `buscarLibros("  ")` | `DatoInvalidoException` |

## HU-007 · Registrar préstamo

| ID | Requisito | Tarea | Condiciones iniciales | Entradas | Resultado esperado |
|---|---|---|---|---|---|
| TEST-032 | HU-007-CA1, RN-002, RN-003 | TASK-008 | F1 | `registrarPrestamo("E-001", "20231004", "Sara Díaz", 08/12/2026)` | Préstamo activo con fecha de préstamo 01/12/2026 y prevista 08/12/2026; E-001 queda *Prestado* |
| TEST-033 | HU-007-CA2, RN-001 | TASK-008 | F1 | `registrarPrestamo("E-002", ...)` | `ReglaNegocioException`: ya está prestado; sigue habiendo un solo préstamo activo de E-002 |
| TEST-034 | HU-007-CA3, RN-002 | TASK-008 | F1 | `registrarPrestamo("E-004", ...)` | `ReglaNegocioException`: dado de baja |
| TEST-035 | HU-007-CA4 | TASK-008 | F1 | `registrarPrestamo("E-999", ...)` | `NoEncontradoException` |
| TEST-036 | HU-007-CA5, RN-004 | TASK-008 | F1 | Fecha prevista 30/11/2026 (ayer) | `DatoInvalidoException`; E-001 sigue *Disponible* |
| TEST-037 | HU-007-CA8, RN-004 | TASK-008 | F1 | Fecha prevista 01/12/2026 (hoy) | Se acepta: préstamo por el día |
| TEST-038 | HU-007-CA9, RN-002, RN-012 | TASK-008 | F1 | `registrarPrestamo("E-003", ...)` (*Solo consulta*) | `ReglaNegocioException`: es de consulta en sala |
| TEST-039 | HU-007-CA7, RN-011 | TASK-008 | F1 | Código o nombre del estudiante vacío o con solo espacios | `DatoInvalidoException` que nombra el campo; E-001 sigue *Disponible* |

## HU-008 · Registrar devolución

| ID | Requisito | Tarea | Condiciones iniciales | Entradas | Resultado esperado |
|---|---|---|---|---|---|
| TEST-040 | HU-008-CA1, RN-003 | TASK-009 | F1 | `registrarDevolucion("E-002")` | El préstamo queda con fecha de devolución 01/12/2026; E-002 queda *Disponible* |
| TEST-041 | HU-008-CA2 | TASK-009 | F1 | `registrarDevolucion("E-001")` (sin préstamo activo) | `ReglaNegocioException`: no tiene préstamo activo |
| TEST-042 | HU-008-CA3 | TASK-009 | F1 | `registrarDevolucion("E-999")` | `NoEncontradoException` |
| TEST-043 | HU-008-CA1, HU-007-CA1, RN-001 | TASK-009 | F1 | Devolver E-002 y prestarlo de nuevo a otro estudiante | El segundo préstamo se acepta; E-002 tiene 2 préstamos en su historial y solo 1 activo |

## HU-009 · Consultar préstamos activos

| ID | Requisito | Tarea | Condiciones iniciales | Entradas | Resultado esperado |
|---|---|---|---|---|---|
| TEST-044 | HU-009-CA1, DEC-012 | TASK-010 | F1 | `listarActivos()` | Dos préstamos: E-002 (prevista 30/11) y luego E-005 (prevista 01/12). No incluye el préstamo devuelto de E-001 |
| TEST-045 | HU-009-CA2 | TASK-010 | F1 con los préstamos de E-002 y E-005 ya devueltos y ambos ejemplares *Disponibles* (sin préstamos activos) | `listarActivos()` | Lista vacía |

## HU-010 · Consultar préstamos vencidos

| ID | Requisito | Tarea | Condiciones iniciales | Entradas | Resultado esperado |
|---|---|---|---|---|---|
| TEST-046 | HU-010-CA1, RN-005 | TASK-010 | F1 | `listarVencidos()` | Solo el préstamo de E-002 (prevista 30/11/2026) |
| TEST-047 | HU-010-CA2, RN-005 | TASK-010 | F1 | `listarVencidos()` | No incluye E-005, que vence hoy |
| TEST-048 | HU-010-CA3, RN-005 | TASK-010 | F1 | `listarVencidos()` | No incluye el préstamo de E-001, devuelto tarde el 15/11/2026 |
| TEST-049 | HU-010-CA4 | TASK-010 | F1 con el préstamo de E-002 ya devuelto y E-002 *Disponible* (queda activo solo E-005, que vence hoy) | `listarVencidos()` | Lista vacía |

## Límite por estudiante (Actividad 9)

| ID | Requisito | Tarea | Condiciones iniciales y acción | Resultado esperado |
|---|---|---|---|---|
| TEST-082 | HU-007-CA10, RN-013 | TASK-013 | Dos préstamos activos y uno devuelto del mismo estudiante. Registrar otro | Se guarda el tercer activo y el ejemplar queda prestado |
| TEST-083 | HU-007-CA10, RN-013 | TASK-013 | Tres activos, uno vencido. Intentar otro con espacios alrededor del mismo código y un nombre distinto | Rechaza con mensaje de límite. No guarda, no añade historial y el ejemplar sigue disponible |
| TEST-084 | RN-013 | TASK-013 | Un estudiante tiene tres activos. Otro estudiante con el mismo nombre y otro código pide un préstamo | Se registra el préstamo del segundo estudiante |
| TEST-085 | RN-013 | TASK-013 | Tres activos del mismo estudiante. Registrar una devolución y solicitar otro préstamo | Se libera un cupo y se registra el nuevo préstamo |
