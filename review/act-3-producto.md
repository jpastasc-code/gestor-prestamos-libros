# Actividad 3 — Proceso con la IA (Especificación del producto)

**Referencia:** Iroko (2026), cap. 3, sec. 3.3. **IA utilizada:** Claude. **Resultado:** `docs/product-spec.md` v1.0.

## 1. Prompt enviado
La sección 3.3 del libro no trae un prompt numerado. Se redactó uno a partir de los elementos de la tabla de esa sección y de lo que pide el taller:
```
Using the approved requirements below, write the product specification for a console application.
Requirements: [docs/requirements.md v1.2]
1. Identify the main use cases (at least: catalog query, loan and return). Do not assume a
   one-to-one mapping between user stories and use cases.
2. For each use case write: ID (CU-NNN) and name; primary actor and goal; preconditions and
   postconditions; numbered main flow; alternative flows and exceptions; related user stories.
3. Describe the user role, the general console journey, first-version priorities and the
   features excluded from the first version.
4. Do not add behavior that is not in the requirements. If the requirements leave a gap,
   list it as a question instead of deciding it.
Write the output in Spanish.
```

## 2. Respuesta de la IA
`docs/product-spec.md`: 9 casos de uso para 11 HU, menú principal propuesto, prioridades y 8 funcionalidades excluidas.

## 3. Vacíos detectados en los requisitos (decididos por el equipo)
| # | Vacío | Decisión del equipo | Resultado |
|---|---|---|---|
| V1 | No se definía qué pasa si falla el guardado en el archivo | La operación se cancela, los datos quedan como estaban y se informa el error | RNF-007 · DEC-011 · requisitos v1.3 |
| V2 | No se definía el orden de los listados | Catálogo por título (ejemplares por código); préstamos por fecha prevista, de la más antigua a la más reciente | HU-005-CA1, HU-009-CA1 · DEC-012 · requisitos v1.3 |

## 4. Supuestos de la IA que el equipo debe confirmar
| # | Supuesto | Dónde | Aprobado | Observación |
|---|---|---|---|---|
| S1 | Al editar un libro, el sistema pregunta qué campo cambiar (título, autor o ambos). Así se cumple el "y/o" de HU-002-CA1 sin contradecir HU-002-CA3 (vacío = rechazo) | CU-002 | [x] | |
| S2 | Dar de baja y cambiar modalidad comparten una opción del menú, porque ambas parten de un ejemplar *Disponible* | CU-004 | [x] | |
| S3 | En el préstamo, el sistema verifica el ejemplar **antes** de pedir los datos del estudiante, para no digitarlos en vano | CU-006 | [x] | |
| S4 | La devolución muestra los datos del préstamo y lo cierra **sin pedir confirmación** | CU-007 | [x] | |
| S5 | Menú principal de 8 opciones + Salir; "Consultar catálogo" y "Consultar préstamos" tienen subopciones | Sección 2 | [x] | |

## 5. Revisión crítica del equipo (criterios del taller)
| Verificar | Aprobado | Observación |
|---|---|---|
| Cada CU tiene ID, actor, objetivo, pre/postcondiciones, flujo numerado, alternativas/excepciones y HU relacionadas | [x] | |
| Los CU son coherentes con los requisitos (ningún flujo contradice una HU, RN o RNF) | [x] | |
| Están cubiertas las situaciones excepcionales de cada criterio de aceptación | [x] | |
| El alcance respeta la primera versión (ningún flujo agrega funciones no pedidas) | [x] | |
| Están los CU de consulta, préstamo y devolución que exige el taller | [x] | |
| No se forzó una correspondencia uno a uno entre HU y CU | [x] | |
| La lista de funcionalidades excluidas es correcta | [x] | |

**Estado:** [x] Aprobado por el equipo
