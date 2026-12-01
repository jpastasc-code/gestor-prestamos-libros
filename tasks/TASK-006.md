# TASK-006 · Gestionar ejemplares

> Actividad 5 · Prompt 3.2 (ver `review/act-5-tareas.md`). Entrada: `docs/technical-spec.md` v1.0 y `docs/requirements.md` v1.3.

| Campo | Detalle |
|---|---|
| Objetivo | Implementar en `CatalogoServicio` el registro, la búsqueda, la baja y el cambio de modalidad de ejemplares. |
| Requisitos | HU-003, HU-004, HU-011, RN-006, RN-008, RN-010, RN-011, RN-012, RNF-007 |
| Casos de uso | CU-003, CU-004 |
| Depende de | TASK-005 |
| Resultado esperado | Los cuatro métodos según `technical-spec.md` sec. 5, con guardado y deshacer como en TASK-005. |
| Pruebas | TEST-011 a TEST-024, TEST-069, TEST-070 (`tests/test-plan.md`, sec. 8) |
| Estado | Implementada y verificada localmente. Revisión del equipo pendiente. |

## Archivos que puede crear o modificar

- `src/co/edu/unal/biblioteca/servicio/CatalogoServicio.java` (métodos `registrarEjemplar`, `buscarEjemplar`, `darDeBaja`, `cambiarModalidad`)

Cualquier otro archivo queda fuera de esta tarea (AGENT.md, regla 3).

## Criterios de aceptación

- [ ] Registra un ejemplar *Disponible* con la modalidad indicada en un libro existente (HU-003-CA1)
- [ ] Rechaza libro inexistente, código repetido en cualquier libro, código vacío o modalidad nula (HU-003-CA2 a CA5)
- [ ] Da de baja solo un ejemplar *Disponible*; rechaza *Prestado*, *Dado de baja* o inexistente (HU-004-CA1 a CA4, RN-008)
- [ ] Cambia la modalidad solo si está *Disponible*; rechaza *Prestado*, *Dado de baja* o inexistente (HU-011-CA1 a CA4, RN-012)
- [ ] Si `guardar()` falla, el ejemplar vuelve a su estado y modalidad anteriores (RNF-007)

## Fuera de esta tarea

Préstamos; listado y búsqueda de libros

## Resultado de implementación

`mvnw.cmd -B -ntp clean test` terminó con código 0. Casos ejecutados: TEST-011, TEST-012, TEST-013, TEST-014, TEST-015, TEST-016, TEST-017, TEST-018, TEST-019, TEST-020, TEST-021, TEST-022, TEST-023, TEST-024, TEST-069, TEST-070. Regresión acumulada: 50 ejecuciones, 0 fallos, 0 errores, 0 omitidas. [Registro de Maven](../review/actividad-7/TASK-006.txt).
