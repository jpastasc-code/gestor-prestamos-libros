# Pruebas de fallos

> Actividad 6 (Iroko, 2026, cap. 3, sec. 3.6). Entradas: `docs/requirements.md` v1.3, `docs/product-spec.md` v1.0 y `tasks/`. Datos de partida y convenciones: `tests/test-plan.md`.

Comprueban que la aplicación falla de forma controlada: archivo dañado, fallo al guardar y entradas inválidas.

## Archivo de datos dañado o ilegible (RNF-003)

| ID | Requisito | Tarea | Condiciones iniciales | Entradas | Resultado esperado |
|---|---|---|---|---|---|
| TEST-064 | RNF-003 | TASK-004 | Archivo con texto que no es JSON (`{libros: [`) | `cargar()` | `PersistenciaException`; el archivo no cambia |
| TEST-065 | RNF-003 | TASK-004 | Archivo JSON con un ejemplar cuyo `idLibro` no existe | `cargar()` | `PersistenciaException`; el archivo no cambia |
| TEST-066 | RNF-003 | TASK-012 | Archivo dañado en una carpeta temporal (`@TempDir`) | `App.ejecutar(ruta, entrada, salida)` | Muestra el problema, **devuelve** el código 1 y el archivo queda igual |

## Fallo al guardar (RNF-007, DEC-017)

| ID | Requisito | Tarea | Condiciones iniciales | Entradas | Resultado esperado |
|---|---|---|---|---|---|
| TEST-067 | RNF-007 | TASK-005 | F1 con un repositorio de prueba cuyo `guardar` lanza `PersistenciaException` | `registrarLibro("L-09", "Aura", "Carlos Fuentes")` | Se propaga `PersistenciaException`; L-09 no está en el catálogo |
| TEST-068 | RNF-007 | TASK-005 | Igual | `editarLibro("L-01", "Nuevo", null)` | `PersistenciaException`; L-01 conserva su título |
| TEST-069 | RNF-007 | TASK-006 | Igual | `registrarEjemplar("L-02", "E-010", PRESTABLE)` | `PersistenciaException`; E-010 no existe |
| TEST-070 | RNF-007 | TASK-006 | Igual | `darDeBaja("E-001")` y `cambiarModalidad("E-001")` | `PersistenciaException` en ambos; E-001 sigue *Disponible* y *Prestable* |
| TEST-071 | RNF-007 | TASK-008 | Igual | `registrarPrestamo("E-001", "20231004", "Sara Díaz", 08/12/2026)` | `PersistenciaException`; no hay préstamo nuevo y E-001 sigue *Disponible* |
| TEST-072 | RNF-007 | TASK-009 | Igual | `registrarDevolucion("E-002")` | `PersistenciaException`; el préstamo sigue activo y E-002 sigue *Prestado* |
| TEST-073 | RNF-007, DEC-017 | TASK-004 | Carpeta temporal con un `biblioteca.json` válido previo y una **carpeta** llamada `biblioteca.json.tmp` (impide crear el archivo temporal en cualquier sistema operativo) | `guardar(datos)` | `PersistenciaException`; `biblioteca.json` queda igual byte a byte |

## Entradas inválidas en la consola (RNF-004)

| ID | Requisito | Tarea | Condiciones iniciales | Entradas | Resultado esperado |
|---|---|---|---|---|---|
| TEST-074 | RNF-004 | TASK-012 | App con datos F1 y entrada simulada: `abc`, `99`, línea vacía, `0` | Ejecutar `MenuConsola` | Muestra un error por cada entrada inválida, vuelve a mostrar el menú y termina solo con `0` |
| TEST-075 | RNF-004 | TASK-012 | Un servicio de prueba que lanza `IllegalStateException` | Elegir esa opción en `MenuConsola` | Muestra «Ocurrió un error inesperado» y el menú sigue |
