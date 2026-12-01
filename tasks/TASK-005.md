# TASK-005 · Registrar y editar libros

> Actividad 5 · Prompt 3.2 (ver `review/act-5-tareas.md`). Entrada: `docs/technical-spec.md` v1.0 y `docs/requirements.md` v1.3.

| Campo | Detalle |
|---|---|
| Objetivo | Implementar en `CatalogoServicio` el registro y la edición de libros, guardando cada cambio y deshaciéndolo si el guardado falla. |
| Requisitos | HU-001, HU-002, RN-006, RN-007, RN-011, RNF-001, RNF-007 · DEC-017 |
| Casos de uso | CU-001, CU-002 |
| Depende de | TASK-002, TASK-003, TASK-004 |
| Resultado esperado | `registrarLibro(id, titulo, autor)` y `editarLibro(id, nuevoTitulo, nuevoAutor)` según `technical-spec.md` sec. 5 y 6. |
| Pruebas | TEST-001 a TEST-009, TEST-067, TEST-068 (`tests/test-plan.md`, sec. 8) |
| Estado | Implementada y verificada localmente. Revisión del equipo pendiente. |

## Archivos que puede crear o modificar

- `src/co/edu/unal/biblioteca/servicio/CatalogoServicio.java` (constructor y métodos `registrarLibro`, `editarLibro`)

Cualquier otro archivo queda fuera de esta tarea (AGENT.md, regla 3).

## Criterios de aceptación

- [ ] Registra un libro nuevo y lo guarda antes de devolverlo (HU-001-CA1, RNF-001)
- [ ] Rechaza un id repetido con `ReglaNegocioException`, distinguiendo mayúsculas (HU-001-CA2, RN-006)
- [ ] Rechaza id, título o autor vacíos o con solo espacios con `DatoInvalidoException` que nombra el campo; guarda los textos con `trim()` (HU-001-CA3, RN-011)
- [ ] Edita título y/o autor; un parámetro `null` significa "no cambiar" (HU-002-CA1)
- [ ] Rechaza editar un id inexistente (`NoEncontradoException`) o con texto vacío, sin cambiar el libro (HU-002-CA2, HU-002-CA3)
- [ ] Si `guardar()` falla, el libro nuevo no queda en memoria o la edición se revierte, y se lanza `PersistenciaException` (RNF-007)

## Fuera de esta tarea

Ejemplares, listado, búsqueda; cualquier impresión en consola

## Supuestos

[SUPUESTO] `CatalogoServicio` recibe en el constructor el `DatosBiblioteca` cargado y el `RepositorioBiblioteca`. La especificación técnica no dice cómo comparten los datos los dos servicios; se propone que ambos reciban la misma instancia.

## Resultado de implementación

`mvnw.cmd -B -ntp clean test` terminó con código 0. Casos ejecutados: TEST-001, TEST-002, TEST-003, TEST-004 (9 invocaciones), TEST-005, TEST-006, TEST-007, TEST-008, TEST-009, TEST-067, TEST-068. Regresión acumulada: 34 ejecuciones, 0 fallos, 0 errores, 0 omitidas. [Registro de Maven](../review/actividad-7/TASK-005.txt).
