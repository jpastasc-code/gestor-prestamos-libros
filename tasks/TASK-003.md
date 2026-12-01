# TASK-003 · Excepciones y reloj

> Actividad 5 · Prompt 3.2 (ver `review/act-5-tareas.md`). Entrada: `docs/technical-spec.md` v1.0 y `docs/requirements.md` v1.3.

| Campo | Detalle |
|---|---|
| Objetivo | Crear la jerarquía de excepciones y la abstracción de la fecha actual. |
| Requisitos | RN-003, RNF-004, RNF-005 · `technical-spec.md` sec. 7 y 8 |
| Casos de uso | Todos |
| Depende de | TASK-001 |
| Resultado esperado | Cuatro excepciones *unchecked* que heredan de `BibliotecaException` y guardan el mensaje para el usuario; `Reloj` con `LocalDate hoy()` y `RelojSistema` que devuelve `LocalDate.now()`. |
| Pruebas | TEST-054 (`tests/test-plan.md`, sec. 8) |
| Estado | Implementada y verificada localmente. Revisión del equipo pendiente. |

## Archivos que puede crear o modificar

- `src/co/edu/unal/biblioteca/excepciones/`: `BibliotecaException.java`, `DatoInvalidoException.java`, `NoEncontradoException.java`, `ReglaNegocioException.java`, `PersistenciaException.java`
- `src/co/edu/unal/biblioteca/servicio/Reloj.java`, `RelojSistema.java`

Cualquier otro archivo queda fuera de esta tarea (AGENT.md, regla 3).

## Criterios de aceptación

- [ ] Las cuatro excepciones heredan de `BibliotecaException`, que hereda de `RuntimeException`
- [ ] `getMessage()` devuelve el mensaje en español recibido en el constructor
- [ ] `RelojSistema.hoy()` devuelve la fecha del equipo

## Fuera de esta tarea

Mensajes concretos de cada error (los define la tarea que lanza la excepción)

## Resultado de implementación

`mvnw.cmd -B -ntp clean test` terminó con código 0. Casos ejecutados: TEST-054. Regresión acumulada: 7 ejecuciones, 0 fallos, 0 errores, 0 omitidas. [Registro de Maven](../review/actividad-7/TASK-003.txt).
