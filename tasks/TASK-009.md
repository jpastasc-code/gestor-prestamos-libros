# TASK-009 · Registrar devolución

> Actividad 5 · Prompt 3.2 (ver `review/act-5-tareas.md`). Entrada: `docs/technical-spec.md` v1.0 y `docs/requirements.md` v1.3.

| Campo | Detalle |
|---|---|
| Objetivo | Implementar en `PrestamoServicio` la búsqueda del préstamo activo de un ejemplar y su devolución. |
| Requisitos | HU-008, RN-001, RN-003, RNF-001, RNF-007 |
| Casos de uso | CU-007 |
| Depende de | TASK-008 |
| Resultado esperado | El préstamo activo se cierra con fecha de devolución = `reloj.hoy()` y el ejemplar vuelve a *Disponible*. |
| Pruebas | TEST-040 a TEST-043, TEST-072, TEST-077 (`tests/test-plan.md`, sec. 8) |
| Estado | Implementada y verificada localmente. Revisión del equipo pendiente. |

## Archivos que puede crear o modificar

- `src/co/edu/unal/biblioteca/servicio/PrestamoServicio.java` (métodos `buscarPrestamoActivo`, `registrarDevolucion`)

Cualquier otro archivo queda fuera de esta tarea (AGENT.md, regla 3).

## Criterios de aceptación

- [ ] Cierra el préstamo con la fecha de hoy y deja el ejemplar *Disponible* (HU-008-CA1)
- [ ] Rechaza un ejemplar sin préstamo activo (HU-008-CA2) y un código inexistente (HU-008-CA3)
- [ ] Si `guardar()` falla, el préstamo sigue activo y el ejemplar sigue *Prestado* (RNF-007)

## Fuera de esta tarea

Multas o cálculo de días de atraso (fuera de alcance)

## Resultado de implementación

`mvnw.cmd -B -ntp clean test` terminó con código 0. Casos ejecutados: TEST-040, TEST-041, TEST-042, TEST-043, TEST-072, TEST-077. Regresión acumulada: 73 ejecuciones, 0 fallos, 0 errores, 0 omitidas. [Registro de Maven](../review/actividad-7/TASK-009.txt).
