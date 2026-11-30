# Actividad 5 — Proceso con la IA (Planificación de tareas)

**Referencia:** Iroko (2026), cap. 3, sec. 3.5. **IA utilizada:** Claude. **Resultado:** `tasks/task-index.md` v1.0 y `tasks/TASK-001.md` a `TASK-012.md`.

## 1. Contexto entregado a la IA
`agent/AGENT.md` (fase actual: Actividad 5), `docs/technical-spec.md` v1.0 y `docs/requirements.md` v1.3, según `agent/context-pack.md`.

## 2. Prompt enviado
Prompt 3.2 *Turn a spec into tasks*, con lo que pide el taller para cada tarea:
```
Turn the approved technical specification below into small, ordered implementation tasks.
Technical spec: [docs/technical-spec.md v1.0]   Requirements: [docs/requirements.md v1.3]
For each task return: ID (TASK-NNN), goal, related requirements (HU/RN/RNF), use cases,
dependencies, files it may create or modify (and nothing else), expected result, verifiable
acceptance criteria, and what is explicitly out of the task.
Order the tasks so each one only depends on earlier ones, and check that every HU, RN and RNF is
covered by at least one task. Do not write code and do not plan tests yet (that is Activity 6).
Write the output in Spanish.
```
**Comparación con el libro.** El texto exacto del Prompt 3.2 (Iroko, 2026, sec. 3.5) es:
```
Use the technical specification below to create an ordered task plan.
Technical specification: [paste spec]
Each task must include: task ID, goal, related requirement, expected output, acceptance check,
and do-not-change boundaries. Keep each task small enough to review.
```
El prompt enviado pide todos sus campos (*task ID, goal, related requirement, expected output, acceptance check* y *do-not-change boundaries*, que en las tareas aparece como "Fuera de esta tarea" y "Archivos que puede crear o modificar"). Además agrega lo que pide el taller: casos de uso, dependencias, orden y cobertura de requisitos.

## 3. Respuesta de la IA
- 12 tareas en orden de dependencia, de TASK-001 (proyecto Maven) a TASK-012 (menú y arranque).
- Cada tarea lista los archivos que puede tocar, criterios de aceptación con los CA de las HU y lo que queda fuera.
- Tabla de cobertura en `task-index.md`: las 11 HU, las 12 RN, los 7 RNF y PER-001 tienen al menos una tarea.

## 4. Supuestos de la IA que el equipo debe confirmar
| # | Supuesto | Tarea | Aprobado | Observación |
|---|---|---|---|---|
| S1 | Los dos servicios reciben **la misma instancia** de `DatosBiblioteca`, el `RepositorioBiblioteca` y (préstamos) el `Reloj` por constructor. La especificación técnica no decía cómo comparten los datos | TASK-005, TASK-008 | [x] | |
| S2 | `RepositorioJson` recibe la **ruta del archivo** en el constructor, para que las pruebas usen una carpeta temporal | TASK-004 | [x] | |
| S3 | `listarCatalogo()` devuelve un tipo de vista simple (libro + ejemplares ordenados + disponibles para préstamo), sin agregar campos al modelo | TASK-007 | [x] | |
| S4 | `LectorEntrada` recibe el lector en el constructor, para probarlo sin teclado | TASK-011 | [x] | |

## 5. Revisión crítica del equipo (criterios del taller)
| Verificar | Aprobado | Observación |
|---|---|---|
| Cada tarea es pequeña y se puede revisar en una sesión | [x] | |
| Cada tarea tiene identificador, objetivo, requisito, resultado esperado, criterio de aceptación y límites de archivos | [x] | |
| El orden respeta las dependencias (ninguna tarea usa algo de una tarea posterior) | [x] | |
| Todo HU, RN y RNF está cubierto (tabla de cobertura en `task-index.md`) | [x] | |
| Ninguna tarea agrega funciones fuera de los requisitos | [x] | |

## 6. Hallazgos de la revisión del equipo
| # | Dónde | Problema | Corrección |
|---|---|---|---|
| H1 | TASK-001 | No incluía el Maven Wrapper; los integrantes sin Maven no podrían construir | Se agrega `mvnw`, `mvnw.cmd` y `.mvn/wrapper/` |
| H2 | TASK-001 | El JAR ejecutable no incluiría Gson, y `java -jar` fallaría desde TASK-004 | Criterio nuevo: JAR con dependencias (p. ej. `maven-shade-plugin`) |
| H3 | TASK-008 | Ubicaba `buscarEjemplar` en TASK-005 (está en TASK-006) y no decía que `PrestamoServicio` recibe `CatalogoServicio` | Supuesto corregido |
| H4 | `task-index.md` | La cobertura de RNF-001 omitía TASK-006, que también guarda datos | Agregada |
| H5 | TASK-001 | Pedía agregar al `.gitignore` entradas que ya existían | Se quita el archivo de la tarea |

**Estado:** [x] Aprobado por el equipo (plan de tareas v1.1)
