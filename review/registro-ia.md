# Registro de interacciones con la IA

Sirve para la entrega final: propuestas **incorrectas, incompletas o inadecuadas** de la IA y cómo se corrigieron.

| ID | Actividad | Prompt | Problema detectado en la respuesta | Corrección del equipo |
|---|---|---|---|---|
| IA-001 | 0 | 4.4 Generate a workspace plan | La propuesta seguía la plantilla genérica de la sección 4.9 sin adaptarla al taller: incluía `deployment-checklist.md` (no hay despliegue) y `TASK-001` antes de tener especificación; no incluía convenciones de ID, registro de IA ni `.gitignore` | Adaptaciones A1–A7 en `docs/workspace-plan.md` |
| IA-002 | 0 | 4.3 Improve an agent instruction file | La plantilla v1 tenía reglas vagas y límites faltantes (detalle abajo) | AGENT.md v2 |
| IA-003 | 1 | 2.1–2.4 | Sin hallazgos en la revisión del equipo | No aplica |
| IA-004 | 2 | 3.1 | La IA supuso que la fecha prevista debía ser **estrictamente posterior** a la del préstamo (RN-004), lo que impedía los préstamos por el día, que sí existen en bibliotecas universitarias | RN-004 cambia a "igual o posterior"; ajuste en HU-007-CA1 y CA5 y nuevo HU-007-CA8 (requisitos v1.1) |
| IA-005 | 2 | 3.1 | Sin hallazgos adicionales en la revisión del equipo | No aplica |
| IA-006 | 2 (detectado en 3) | 3.1 | Los requisitos generados por la IA no definían qué pasa si falla el guardado ni el orden de los listados. Se detectó al redactar los casos de uso | El equipo decidió (DEC-011, DEC-012): RNF-007 y orden en HU-005-CA1 y HU-009-CA1 (requisitos v1.3) |
| IA-007 | 3 | Product specification | Sin hallazgos adicionales en la revisión del equipo (supuestos S1–S5 aprobados) | No aplica |
| IA-008 | 3 | Product specification | Al cerrar la Act. 3, la IA no copió las decisiones DEC-011 y DEC-012 a `docs/decisions.md`, aunque los demás documentos ya las citaban | Se agregaron en la Act. 4. Lección: verificar que cada DEC citada exista en `decisions.md` |
| IA-009 | 4 | Technical design | Sin hallazgos adicionales en la revisión del equipo (decisiones D1–D7 aprobadas) | No aplica |
| IA-010 | 4 (detectado en 5) | Technical design | La especificación técnica no definía cómo comparten los datos los dos servicios ni de dónde sale la ruta del archivo. Se detectó al partir el diseño en tareas | Supuestos S1 y S2 en `review/act-5-tareas.md`, aprobados por el equipo |
| IA-011 | 5 | 3.2 Turn a spec into tasks | El plan omitía el Maven Wrapper y el empaquetado de Gson dentro del JAR (TASK-001); ubicaba `buscarEjemplar` en la tarea equivocada (TASK-008); la cobertura de RNF-001 omitía TASK-006; pedía cambios ya hechos en `.gitignore` | Correcciones H1 a H5 (`review/act-5-tareas.md`); plan de tareas v1.1 |
| IA-012 | 6 | Test planning | Pruebas de arranque basadas en `System.exit` (no se pueden ejecutar en JUnit) y una de ellas sobre el archivo real de datos; fallo de escritura simulado con permisos que no funcionan en Windows; datos de partida que incumplían la invariante DEC-016 | Correcciones A1 a A4 (`review/act-6-pruebas.md`); plan de pruebas v1.1 y criterio nuevo en TASK-012 |
| IA-013 | 7 | 3.3 Implement one task | El paquete carecía de los dos scripts del Wrapper y agrupaba en un bucle las nueve entradas de TEST-004 que el plan exige parametrizar. El menú inicial esperaba lectura antes de mostrar sus opciones y el registro de ejemplar usaba un error genérico para modalidad inválida | Se incorporaron los scripts oficiales, se parametrizó TEST-004 y se corrigieron la salida inicial y el mensaje de CU-003 |
| IA-014 | 8 | Stage gate review (adaptación) | El flujo de ramas encadenadas propuesto para la Actividad 7 dejó once tareas fuera de main al fusionar cada PR en su base original. La suite anterior tampoco comprobaba el ancho del año | Se contrastaron las bases con GitHub, se integró el árbol completo en la rama de revisión y se reprodujo el hallazgo de RNF-006 con el JAR |

> Registren aquí solo problemas **reales** que ustedes detecten. No inventen errores.

---

## IA-002 · Revisión de AGENT.md

### AGENT.md v1 (plantilla de la sección 4.7)
```
Project goal: Aplicación de consola para préstamos de libros.
Current stage: intent
Use these folders: docs/, tasks/, tests/, src/, review/
Rules:
1. Follow the current task only.
2. Do not add unrequested features.
3. Do not change unrelated files.
4. Ask before making assumptions that affect scope, security, data, or architecture.
5. Explain important changes in simple language.
6. Connect every implementation change to a requirement and a test check.
Output format: Summary · Files affected · Requirement covered · Tests to run · Risks or assumptions
```

### Hallazgos de la revisión (Prompt 4.3)
| Tipo | Hallazgo | Cambio en v2 |
|---|---|---|
| Regla vaga | El objetivo no dice qué hace el sistema ni para quién | Objetivo con actor, datos y regla clave |
| Límite faltante | No declara lo que está fuera de alcance | Sección "Fuera de alcance" |
| Límite faltante | No impide generar artefactos de fases futuras | Regla 1 |
| Límite faltante | No impide agregar dependencias o librerías | Regla 2 |
| Regla vaga | "Unrelated files" no define qué hacer si se necesita otro archivo | Regla 3: detenerse y preguntar |
| Cambio no controlado | No indica qué hacer si debe continuar con un supuesto | Regla 4: etiqueta `[SUPUESTO]` |
| Cambio no controlado | No define qué documento manda ante contradicciones | Regla 5: `docs/` aprobados prevalecen |
| Pruebas faltantes | No prohíbe alterar pruebas para que pasen | Regla 7 |
| Pruebas faltantes | No exige honestidad sobre lo ejecutado | Regla 8 |
| Omisión | Faltaban `agent/` y `ops/` y las convenciones de ID | Tabla de carpetas + referencia a convenciones |
| Omisión | Lenguaje e idioma no definidos | Java; respuestas en español |

### Revisión del equipo
[x] El equipo validó que las reglas de la v2 son adecuadas y no sobrantes.
