# TASK-007 · Listar y buscar en el catálogo

> Actividad 5 · Prompt 3.2 (ver `review/act-5-tareas.md`). Entrada: `docs/technical-spec.md` v1.0 y `docs/requirements.md` v1.3.

| Campo | Detalle |
|---|---|
| Objetivo | Implementar en `CatalogoServicio` el listado ordenado del catálogo y la búsqueda por título o autor. |
| Requisitos | HU-005, HU-006 · DEC-009, DEC-012 |
| Casos de uso | CU-005 |
| Depende de | TASK-006 |
| Resultado esperado | Libros ordenados por título, cada uno con sus ejemplares ordenados por código, y una búsqueda que filtra ese mismo resultado. |
| Pruebas | TEST-025 a TEST-031 (`tests/test-plan.md`, sec. 8) |
| Estado | Implementada y verificada localmente. Revisión del equipo pendiente. |

## Archivos que puede crear o modificar

- `src/co/edu/unal/biblioteca/servicio/CatalogoServicio.java` (métodos `listarCatalogo`, `buscarLibros`)

Cualquier otro archivo queda fuera de esta tarea (AGENT.md, regla 3).

## Criterios de aceptación

- [ ] El listado viene ordenado por título y los ejemplares por código (HU-005-CA1)
- [ ] Permite obtener la cantidad de ejemplares *Disponible* y *Prestable* de cada libro (HU-005-CA1)
- [ ] Con el catálogo vacío devuelve una lista vacía (la consola muestra el mensaje, HU-005-CA2)
- [ ] La búsqueda encuentra el texto en el título **o** en el autor, sin distinguir mayúsculas (HU-006-CA1)
- [ ] Sin coincidencias devuelve una lista vacía (HU-006-CA2); con texto vacío lanza `DatoInvalidoException` (HU-006-CA3)

## Fuera de esta tarea

Formato de impresión (es de `MenuConsola`); búsqueda que ignore tildes (supuesto S3)

## Supuestos

[SUPUESTO] El resultado es una lista de un tipo de vista simple (libro + ejemplares ordenados + disponibles para préstamo). Se define en la implementación sin agregar campos al modelo.

## Resultado de implementación

`mvnw.cmd -B -ntp clean test` terminó con código 0. Casos ejecutados: TEST-025, TEST-026, TEST-027, TEST-028, TEST-029, TEST-030, TEST-031. Regresión acumulada: 57 ejecuciones, 0 fallos, 0 errores, 0 omitidas. [Registro de Maven](../review/actividad-7/TASK-007.txt).
