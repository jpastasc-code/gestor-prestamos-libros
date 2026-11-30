# Actividad 6 — Proceso con la IA (Planificación de pruebas)

**Referencia:** Iroko (2026), cap. 3, sec. 3.6. **IA utilizada:** Claude. **Resultado:** `tests/test-plan.md` v1.0 y los cuatro archivos de casos (81 pruebas, TEST-001 a TEST-081).

## 1. Contexto entregado a la IA
`agent/AGENT.md` (fase actual: Actividad 6), `docs/requirements.md` v1.3 y `docs/product-spec.md` v1.0, según `agent/context-pack.md`. Además se entregó `tasks/` v1.0, para asignar cada prueba a la tarea que la debe hacer pasar.

## 2. Prompt enviado
La sección 3.6 no trae un prompt numerado. Se redactó uno con lo que pide el taller:
```
Before any code is written, derive a test plan from the approved requirements below.
Requirements: [docs/requirements.md v1.3]   Product spec: [docs/product-spec.md v1.0]
Tasks: [tasks/ v1.0]
Include acceptance tests (at least one per acceptance criterion), unit tests, failure tests
(corrupted data file, failed save, invalid input) and integration tests where they add value.
For each test return: ID (TEST-NNN), related requirement (HU-CA/RN/RNF), task, initial
conditions, inputs and expected result. Define one shared set of initial data and the test
doubles needed (fixed clock, in-memory repository). Check that every acceptance criterion, RN and
RNF has at least one test, and say which requirements cannot be automated and why.
Do not write test code yet (that is Activity 7). Write the output in Spanish.
```

## 3. Respuesta de la IA
- **81 pruebas:** 49 de aceptación, 14 unitarias, 12 de fallos y 6 de integración.
- Un conjunto de datos de partida **F1** con reloj fijo en 01/12/2026, que reúne un préstamo vencido, uno que vence hoy y uno devuelto tarde, para probar HU-010 con los mismos datos.
- Tres dobles de prueba: `RelojFijo`, `RepositorioEnMemoria` y `RepositorioQueFalla`.
- Cobertura: todos los CA de las 11 HU, las 12 RN y los 7 RNF tienen al menos una prueba. PER-001 y la legibilidad de los mensajes (RNF-005) se verifican a mano en la Act. 8.
- Cada tarea (`tasks/TASK-NNN.md`) ahora lista sus pruebas, y `docs/traceability.md` tiene la columna *Prueba* completa.

## 4. Supuestos de la IA que el equipo debe confirmar
| # | Supuesto | Pruebas | Aprobado | Observación |
|---|---|---|---|---|
| S1 | El formato de fecha (HU-007-CA6) se prueba en `LectorEntrada` y en el recorrido por consola, no en `PrestamoServicio`: el servicio recibe un `LocalDate` ya convertido (`technical-spec.md` sec. 6) | TEST-056, TEST-080 | [x] | |
| S2 | Un archivo con un ejemplar cuyo libro no existe se considera **dañado** (RNF-003). La especificación técnica solo nombraba la invariante del estado `PRESTADO` | TEST-065 | [x] | |
| S3 | Los identificadores distinguen mayúsculas: `l-01` es distinto de `L-01` (D6 de la Act. 4) | TEST-003 | [x] | |
| S4 | Una tarea se cierra solo si pasan **todas** sus pruebas; no se aceptan tareas con pruebas en rojo | — | [x] | |

## 5. Revisión crítica del equipo (criterios del taller)
| Verificar | Aprobado | Observación |
|---|---|---|
| Cada prueba tiene requisito, condiciones iniciales, entradas y resultado esperado | [x] | |
| Hay pruebas de aceptación, unitarias, de fallos y de integración | [x] | |
| Todo CA, RN y RNF tiene al menos una prueba (`tests/test-plan.md` sec. 9) | [x] | |
| Los resultados esperados salen de los requisitos, no de una implementación supuesta | [x] | |
| Los datos F1 y las fechas son correctos (vencido el 30/11, vence hoy el 01/12, devuelto tarde el 15/11) | [x] | |
| Ninguna prueba exige algo que no esté en los requisitos | [x] | |

## 6. Hallazgos de la revisión del equipo
| # | Dónde | Problema | Corrección |
|---|---|---|---|
| A1 | TEST-066, TEST-078 | Pedían ejecutar `App` y comprobar el código de salida: `System.exit` cierra JUnit y en Java 17 no se puede interceptar de forma práctica. TEST-066 además usaba `datos/biblioteca.json`, en contra de la sec. 3 del plan | `App.ejecutar(ruta, entrada, salida)` devuelve el código y se prueba con `@TempDir`; criterio nuevo en TASK-012 |
| A2 | TEST-073 | Una carpeta "sin permiso de escritura" no se puede crear de forma confiable desde Java en Windows | El fallo se provoca con una **carpeta** llamada `biblioteca.json.tmp` |
| A3 | TEST-045, TEST-049 | Sus datos de partida dejaban ejemplares *Prestados* sin préstamo activo, lo que incumple DEC-016 | Los préstamos se marcan devueltos y los ejemplares *Disponibles*; regla agregada en el plan, sec. 3 |
| A4 | `test-plan.md` | Decía `mvn test` y `tasks/` v1.0 (anterior a la revisión de la Act. 5) | `mvnw.cmd test` y `tasks/` v1.1 |

**Estado:** [x] Aprobado por el equipo (plan de pruebas v1.1)
