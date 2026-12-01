# TASK-004 · Persistencia en JSON

> Actividad 5 · Prompt 3.2 (ver `review/act-5-tareas.md`). Entrada: `docs/technical-spec.md` v1.0 y `docs/requirements.md` v1.3.

| Campo | Detalle |
|---|---|
| Objetivo | Implementar la carga y el guardado de `DatosBiblioteca` en `datos/biblioteca.json` con Gson. |
| Requisitos | RNF-001, RNF-002, RNF-003 · DEC-013, DEC-016, DEC-017 |
| Casos de uso | CU-009 |
| Depende de | TASK-002, TASK-003 |
| Resultado esperado | Un repositorio que escribe el JSON en UTF-8 con fechas ISO, de forma atómica (`.tmp` + `Files.move` con `ATOMIC_MOVE`), y que al cargar verifica la invariante de DEC-016. |
| Pruebas | TEST-059 a TEST-065, TEST-073 (`tests/test-plan.md`, sec. 8) |
| Estado | Implementada y verificada localmente. Revisión del equipo pendiente. |

## Archivos que puede crear o modificar

- `src/co/edu/unal/biblioteca/persistencia/RepositorioBiblioteca.java` (interfaz `cargar()` y `guardar(DatosBiblioteca)`)
- `src/co/edu/unal/biblioteca/persistencia/RepositorioJson.java` (recibe la ruta del archivo en el constructor; incluye el adaptador de `LocalDate`)

Cualquier otro archivo queda fuera de esta tarea (AGENT.md, regla 3).

## Criterios de aceptación

- [ ] Si el archivo no existe, `cargar()` devuelve un `DatosBiblioteca` vacío sin crear el archivo (RNF-002)
- [ ] Guardar y volver a cargar devuelve los mismos libros, ejemplares y préstamos, con tildes y eñes intactas (RNF-001)
- [ ] Las fechas quedan en el archivo como `AAAA-MM-DD`
- [ ] Si el JSON es inválido, o un ejemplar está `PRESTADO` sin préstamo activo (o al revés), `cargar()` lanza `PersistenciaException` y el archivo no cambia (RNF-003)
- [ ] Si la escritura falla, `guardar()` lanza `PersistenciaException` y el archivo anterior queda intacto

## Fuera de esta tarea

Reglas de negocio; creación de la carpeta `datos/` fuera de `guardar()`; copias de respaldo o versiones del archivo

## Supuestos

[SUPUESTO] La ruta del archivo se pasa al constructor para que las pruebas usen una carpeta temporal. `App` usará `datos/biblioteca.json` (TASK-012).

## Resultado de implementación

`mvnw.cmd -B -ntp clean test` terminó con código 0. Casos ejecutados: TEST-059, TEST-060, TEST-061, TEST-062, TEST-063, TEST-064, TEST-065, TEST-073. Regresión acumulada: 15 ejecuciones, 0 fallos, 0 errores, 0 omitidas. [Registro de Maven](../review/actividad-7/TASK-004.txt).
