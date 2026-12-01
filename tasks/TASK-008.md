# TASK-008 · Registrar préstamo

> Actividad 5 · Prompt 3.2 (ver `review/act-5-tareas.md`). Entrada: `docs/technical-spec.md` v1.0 y `docs/requirements.md` v1.3.

| Campo | Detalle |
|---|---|
| Objetivo | Implementar en `PrestamoServicio` la verificación de que un ejemplar se puede prestar y el registro del préstamo. |
| Requisitos | HU-007, RN-001, RN-002, RN-003, RN-004, RN-011, RN-012, RNF-001, RNF-007 |
| Casos de uso | CU-006 |
| Depende de | TASK-006 |
| Resultado esperado | `verificarPrestable(codigo)` y `registrarPrestamo(codigo, codEst, nombreEst, fechaPrevista)` según `technical-spec.md` sec. 5 y 6. |
| Pruebas | TEST-032 a TEST-039, TEST-071, TEST-076 (`tests/test-plan.md`, sec. 8) |
| Estado | Implementada y verificada localmente. Revisión del equipo pendiente. |

## Archivos que puede crear o modificar

- `src/co/edu/unal/biblioteca/servicio/PrestamoServicio.java` (constructor y métodos `verificarPrestable`, `registrarPrestamo`)

Cualquier otro archivo queda fuera de esta tarea (AGENT.md, regla 3).

## Criterios de aceptación

- [ ] Registra el préstamo con fecha de préstamo = `reloj.hoy()` y deja el ejemplar *Prestado* (HU-007-CA1, RN-003)
- [ ] Rechaza ejemplar *Prestado*, *Dado de baja*, de *Solo consulta* o inexistente, con el motivo (HU-007-CA2, CA3, CA4, CA9)
- [ ] Rechaza fecha prevista anterior a hoy y acepta fecha igual a hoy (HU-007-CA5, CA8, RN-004)
- [ ] Rechaza código o nombre de estudiante vacíos (HU-007-CA7)
- [ ] Si `guardar()` falla, no queda el préstamo y el ejemplar vuelve a *Disponible* (RNF-007)

## Fuera de esta tarea

Validación del formato DD/MM/AAAA (es de `LectorEntrada`, TASK-011); límite de préstamos por estudiante (fuera del alcance de la Actividad 7, incorporado después en [TASK-013](TASK-013.md))

## Supuestos

[SUPUESTO] `PrestamoServicio` recibe en el constructor el mismo `DatosBiblioteca`, el `RepositorioBiblioteca`, un `Reloj` y el `CatalogoServicio`. Para buscar el ejemplar usa `CatalogoServicio.buscarEjemplar` (creado en TASK-006).

## Resultado de implementación

`mvnw.cmd -B -ntp clean test` terminó con código 0. Casos ejecutados: TEST-032, TEST-033, TEST-034, TEST-035, TEST-036, TEST-037, TEST-038, TEST-039, TEST-071, TEST-076. Regresión acumulada: 67 ejecuciones, 0 fallos, 0 errores, 0 omitidas. [Registro de Maven](../review/actividad-7/TASK-008.txt).
