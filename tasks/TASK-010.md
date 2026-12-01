# TASK-010 · Consultar préstamos activos y vencidos

> Actividad 5 · Prompt 3.2 (ver `review/act-5-tareas.md`). Entrada: `docs/technical-spec.md` v1.0 y `docs/requirements.md` v1.3.

| Campo | Detalle |
|---|---|
| Objetivo | Implementar en `PrestamoServicio` las consultas de préstamos activos y vencidos. |
| Requisitos | HU-009, HU-010, RN-005 · DEC-012 |
| Casos de uso | CU-008 |
| Depende de | TASK-009 |
| Resultado esperado | Dos listas ordenadas por fecha prevista ascendente; la de vencidos filtra con `estaVencido(reloj.hoy())`. |
| Pruebas | TEST-044 a TEST-049 (`tests/test-plan.md`, sec. 8) |
| Estado | Implementada y verificada localmente. Revisión del equipo pendiente. |

## Archivos que puede crear o modificar

- `src/co/edu/unal/biblioteca/servicio/PrestamoServicio.java` (métodos `listarActivos`, `listarVencidos`)

Cualquier otro archivo queda fuera de esta tarea (AGENT.md, regla 3).

## Criterios de aceptación

- [ ] `listarActivos()` devuelve solo préstamos sin devolución, ordenados por fecha prevista (HU-009-CA1)
- [ ] `listarVencidos()` excluye los que vencen hoy y los ya devueltos (HU-010-CA1 a CA3)
- [ ] Sin préstamos devuelven listas vacías (HU-009-CA2, HU-010-CA4)

## Fuera de esta tarea

Formato de impresión; consultas por estudiante

## Resultado de implementación

`mvnw.cmd -B -ntp clean test` terminó con código 0. Casos ejecutados: TEST-044, TEST-045, TEST-046, TEST-047, TEST-048, TEST-049. Regresión acumulada: 79 ejecuciones, 0 fallos, 0 errores, 0 omitidas. [Registro de Maven](../review/actividad-7/TASK-010.txt).
