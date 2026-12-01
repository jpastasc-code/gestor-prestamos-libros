# TASK-012 · Menú de consola y arranque

> Actividad 5 · Prompt 3.2 (ver `review/act-5-tareas.md`). Entrada: `docs/technical-spec.md` v1.0 y `docs/requirements.md` v1.3.

| Campo | Detalle |
|---|---|
| Objetivo | Implementar `MenuConsola` con el menú principal de `product-spec.md` sec. 2 y completar `App`, que arma los objetos y carga los datos. |
| Requisitos | PER-001, RNF-001, RNF-002, RNF-003, RNF-004, RNF-005, RNF-006, CU-009 |
| Casos de uso | CU-001 a CU-009 |
| Depende de | TASK-007, TASK-010, TASK-011 |
| Resultado esperado | Una aplicación que se usa de principio a fin por consola: opciones 0 a 8, mensajes en español y errores que no la cierran. |
| Pruebas | TEST-066, TEST-074, TEST-075, TEST-078 a TEST-081 (`tests/test-plan.md`, sec. 8) |
| Estado | Implementada y verificada localmente. Revisión del equipo pendiente. |

## Archivos que puede crear o modificar

- `src/co/edu/unal/biblioteca/consola/MenuConsola.java`
- `src/co/edu/unal/biblioteca/App.java`

Cualquier otro archivo queda fuera de esta tarea (AGENT.md, regla 3).

## Criterios de aceptación

- [ ] Muestra el menú con las opciones 1 a 8 y 0 = Salir, y vuelve a él después de cada operación (RNF-005)
- [ ] Cada opción llama al servicio que le corresponde y muestra una confirmación o el mensaje de la excepción (RNF-005)
- [ ] Una opción inválida o un error inesperado muestran un mensaje y el menú sigue (RNF-004)
- [ ] Al iniciar sin archivo arranca vacía; con archivo dañado muestra el problema y termina con código 1 sin modificarlo (RNF-002, RNF-003)
- [ ] `App` tiene un método `ejecutar(rutaDatos, entrada, salida)` que **devuelve** el código de salida (0 normal, 1 archivo dañado); `main` solo llama `System.exit(ejecutar(...))` con `datos/biblioteca.json`, el teclado y la pantalla. Así TEST-066 y TEST-078 se prueban sin cerrar JUnit
- [ ] El catálogo, los préstamos y las fechas se muestran con la información y el formato de HU-005-CA1, HU-009-CA1 y RNF-006

## Fuera de esta tarea

Colores, limpieza de pantalla, autenticación, opciones que no están en el menú aprobado

## Resultado de implementación

`mvnw.cmd -B -ntp clean test` terminó con código 0. Casos ejecutados: TEST-066, TEST-074, TEST-075, TEST-078, TEST-079, TEST-080, TEST-081. Regresión acumulada: 90 ejecuciones, 0 fallos, 0 errores, 0 omitidas. [Registro de Maven](../review/actividad-7/TASK-012.txt).

El JAR incluye Gson y el punto de entrada. Tres ejecuciones con salida 0 en un directorio temporal: alta de libro, ejemplar y préstamo; recarga, consulta y devolución; nueva recarga con ejemplar disponible y sin préstamos activos.
