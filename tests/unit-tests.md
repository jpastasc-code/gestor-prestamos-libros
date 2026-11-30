# Pruebas unitarias

> Actividad 6 (Iroko, 2026, cap. 3, sec. 3.6). Entradas: `docs/requirements.md` v1.3, `docs/product-spec.md` v1.0 y `tasks/`. Datos de partida y convenciones: `tests/test-plan.md`.

Prueban una clase aislada: el modelo, las excepciones, `LectorEntrada` y `RepositorioJson` (este último, con archivos en una carpeta temporal).

## Modelo (`Prestamo`, enumeraciones)

| ID | Requisito | Tarea | Condiciones iniciales | Entradas | Resultado esperado |
|---|---|---|---|---|---|
| TEST-050 | RN-005 | TASK-002 | Préstamo activo con prevista 30/11/2026 | `estaVencido(01/12/2026)` | `true` |
| TEST-051 | RN-005 | TASK-002 | Préstamo activo con prevista 01/12/2026 | `estaVencido(01/12/2026)` | `false` |
| TEST-052 | RN-005 | TASK-002 | Préstamo con prevista 10/11/2026 y devolución 15/11/2026 | `estaActivo()` y `estaVencido(01/12/2026)` | `false` y `false` |
| TEST-053 | RN-009, RN-012 | TASK-002 | — | `EstadoEjemplar.values()` y `Modalidad.values()` | Exactamente `DISPONIBLE`, `PRESTADO`, `DADO_DE_BAJA` y `PRESTABLE`, `SOLO_CONSULTA` |

## Excepciones y reloj

| ID | Requisito | Tarea | Condiciones iniciales | Entradas | Resultado esperado |
|---|---|---|---|---|---|
| TEST-054 | RNF-005 | TASK-003 | — | `new ReglaNegocioException("El ejemplar E-001 ya está prestado.")` | Es una `BibliotecaException` y un `RuntimeException`; `getMessage()` devuelve el texto |

## `LectorEntrada`

| ID | Requisito | Tarea | Condiciones iniciales | Entradas | Resultado esperado |
|---|---|---|---|---|---|
| TEST-055 | RNF-006 | TASK-011 | Entrada `05/12/2026` | `leerFecha()` | `LocalDate` 2026-12-05 |
| TEST-056 | HU-007-CA6, RNF-006 | TASK-011 | Entradas `2026-12-05`, `5/12`, `31/02/2026`, `abc`, vacío | `leerFecha()` | `DatoInvalidoException` con el texto «DD/MM/AAAA» en cada caso |
| TEST-057 | RNF-004 | TASK-011 | Menú con opciones 0 a 8; entradas `9`, `-1`, `abc`, vacío | `leerOpcion(0, 8)` | `DatoInvalidoException` en cada caso; con `3` devuelve 3 |
| TEST-058 | RNF-006 | TASK-011 | — | `formatear(LocalDate 2026-12-05)` | `05/12/2026` |

## `RepositorioJson`

| ID | Requisito | Tarea | Condiciones iniciales | Entradas | Resultado esperado |
|---|---|---|---|---|---|
| TEST-059 | RNF-002 | TASK-004 | Carpeta temporal sin archivo | `cargar()` | `DatosBiblioteca` con las tres listas vacías; el archivo sigue sin existir |
| TEST-060 | RNF-001 | TASK-004 | Carpeta temporal; datos F1 | `guardar(F1)` y luego `cargar()` con un repositorio nuevo | Mismos libros, ejemplares y préstamos; «Cien años de soledad» y «Cortázar» con tildes intactas |
| TEST-061 | RNF-006 | TASK-004 | Datos F1 guardados | Leer el archivo como texto | Las fechas aparecen como `"2026-11-30"` (ISO) y el archivo está en UTF-8 |
| TEST-062 | RNF-003, DEC-016 | TASK-004 | Archivo con un ejemplar `PRESTADO` y ningún préstamo activo para él | `cargar()` | `PersistenciaException`; el archivo no cambia (mismo contenido byte a byte) |
| TEST-063 | RNF-003, DEC-016 | TASK-004 | Archivo con un préstamo activo de un ejemplar en estado `DISPONIBLE` | `cargar()` | `PersistenciaException`; el archivo no cambia |
