# TASK-011 · Lectura de entradas por consola

> Actividad 5 · Prompt 3.2 (ver `review/act-5-tareas.md`). Entrada: `docs/technical-spec.md` v1.0 y `docs/requirements.md` v1.3.

| Campo | Detalle |
|---|---|
| Objetivo | Implementar `LectorEntrada`, que lee líneas y convierte opciones de menú y fechas DD/MM/AAAA. |
| Requisitos | RNF-004, RNF-006, HU-007-CA6 |
| Casos de uso | Todos |
| Depende de | TASK-003 |
| Resultado esperado | Métodos para leer texto, leer una opción dentro de un rango y leer una fecha DD/MM/AAAA estricta. |
| Pruebas | TEST-055 a TEST-058 (`tests/test-plan.md`, sec. 8) |
| Estado | Implementada y verificada localmente. Revisión del equipo pendiente. |

## Archivos que puede crear o modificar

- `src/co/edu/unal/biblioteca/consola/LectorEntrada.java` (recibe un `BufferedReader` o `Scanner` en el constructor, para poder probarlo sin teclado)

Cualquier otro archivo queda fuera de esta tarea (AGENT.md, regla 3).

## Criterios de aceptación

- [ ] Una fecha válida (`05/12/2026`) se convierte a `LocalDate`
- [ ] Una fecha mal escrita (`2026-12-05`, `5/12`, `31/02/2026`) lanza `DatoInvalidoException` con el formato esperado (HU-007-CA6, RNF-006)
- [ ] Una opción no numérica o fuera de rango lanza `DatoInvalidoException`, sin cerrar el programa (RNF-004)
- [ ] Formatea un `LocalDate` como DD/MM/AAAA para mostrarlo (RNF-006)

## Fuera de esta tarea

Reglas de negocio (fecha anterior a hoy se valida en TASK-008)

## Resultado de implementación

`mvnw.cmd -B -ntp clean test` terminó con código 0. Casos ejecutados: TEST-055, TEST-056, TEST-057, TEST-058. Regresión acumulada: 83 ejecuciones, 0 fallos, 0 errores, 0 omitidas. [Registro de Maven](../review/actividad-7/TASK-011.txt).
