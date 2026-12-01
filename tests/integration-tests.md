# Pruebas de integración

> Actividad 6 (Iroko, 2026, cap. 3, sec. 3.6). Entradas: `docs/requirements.md` v1.3, `docs/product-spec.md` v1.0 y `tasks/`. Datos de partida y convenciones: `tests/test-plan.md`.

Prueban varias piezas juntas: servicios con el archivo real y la consola con entrada simulada.

## Servicios + `RepositorioJson` real (carpeta temporal)

| ID | Requisito | Tarea | Condiciones iniciales | Entradas | Resultado esperado |
|---|---|---|---|---|---|
| TEST-076 | RNF-001, HU-001, HU-003, HU-007 | TASK-008 | Carpeta temporal sin archivo; reloj fijo 01/12/2026 | Registrar L-01, E-001 y un préstamo; crear servicios y repositorio nuevos sobre el mismo archivo (simula cerrar y abrir) | Al recargar, L-01 existe, E-001 está *Prestado* y el préstamo está activo con sus fechas |
| TEST-077 | RNF-001, HU-008 | TASK-009 | Igual, con el préstamo anterior | Registrar la devolución y recargar | E-001 *Disponible*; el préstamo tiene fecha de devolución 01/12/2026 |
| TEST-078 | RNF-002, CU-009 | TASK-012 | Carpeta temporal sin archivo | `App.ejecutar(ruta, entrada, salida)` con entrada `5`, `1`, `0` (listar catálogo y salir) | Muestra el mensaje de catálogo vacío y **devuelve** el código 0 |

## Recorrido completo por consola (`MenuConsola` con entrada simulada)

| ID | Requisito | Tarea | Condiciones iniciales | Entradas | Resultado esperado |
|---|---|---|---|---|---|
| TEST-079 | RNF-005, RNF-006, HU-001, HU-003, HU-007, HU-009 | TASK-012 | Sin archivo; reloj fijo 01/12/2026 | Registrar libro, registrar ejemplar, prestarlo con fecha `08/12/2026`, consultar activos, salir | Cada paso muestra una confirmación en español; la consulta muestra el préstamo con fechas `01/12/2026` y `08/12/2026` |
| TEST-080 | RNF-005, HU-007-CA6 | TASK-012 | Datos F1 | Registrar préstamo de E-001 con fecha `2026-12-08` | Muestra «Fecha inválida. Use DD/MM/AAAA.» y vuelve al menú sin registrar nada |
| TEST-081 | RNF-005, HU-005-CA1 | TASK-012 | Datos F1 | Opción 5 → listar | Muestra cada libro con id, título, autor y disponibles para préstamo, y cada ejemplar con código, estado y modalidad |

## Límite por estudiante (Actividad 9)

| ID | Requisito | Tarea | Condiciones iniciales y acción | Resultado esperado |
|---|---|---|---|---|
| TEST-086 | RN-013, DEC-018 | TASK-013 | Cargar JSON anterior con cuatro activos del mismo estudiante e intentar un préstamo nuevo | Se carga el historial. Se rechaza el préstamo sin cambiar el archivo. Una devolución sigue permitida |
| TEST-087 | HU-007-CA10, RN-013, RNF-005 | TASK-013 | Usar la opción 6 con estudiante que tiene tres activos. Consultar activos y salir | Se informa el límite, se muestra el menú y los tres préstamos siguen activos |
