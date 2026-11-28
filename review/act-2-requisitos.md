# Actividad 2 — Proceso con la IA (Prompt 3.1)

**Referencia:** Iroko (2026), cap. 3, sec. 3.2. **IA utilizada:** Claude. **Resultado:** `docs/requirements.md` v1.0.

---

## 1. Decisiones previas (preguntas abiertas de `intent.md`)
| # | Pregunta | Respuesta del equipo | Decisión |
|---|---|---|---|
| Q1 | ¿Se pueden editar o eliminar libros y ejemplares? | Editar título y autor del libro; dar de baja ejemplares no prestados | DEC-006 |
| Q2 | ¿Quién asigna los identificadores? | Los ingresa el bibliotecario; el sistema valida que no se repitan | DEC-007 |
| Q3 | ¿La fecha del préstamo se ingresa o es automática? | Automática (fecha del día) | DEC-008 |
| Q4 | ¿Cómo se consulta el catálogo? | Listar todo + buscar por título o autor | DEC-009 |

Q1 y Q4 amplían CAP-1 y CAP-2, así que `intent.md` pasa a la **v1.1**.

## 2. Prompt enviado
Prompt 3.1 del libro, con las instrucciones adicionales que pide el taller:
```
Use this Engineering Intent Document to draft clear software requirements.
Intent: [docs/intent.md v1.1 + decisiones DEC-006 a DEC-009]
Return functional requirements, non-functional requirements, business rules, permissions,
constraints, and acceptance criteria. Do not choose implementation tools yet.
Additional instructions:
- Write functional requirements as user stories with IDs HU-001, HU-002, ... Each story must
  have verifiable acceptance criteria (IDs HU-NNN-CAn, Given/When/Then style).
- Write non-functional requirements (RNF-NNN), business rules (RN-NNN), permissions (PER-NNN)
  and constraints (RES-NNN) as explicit, identified and verifiable statements. Do not force
  them into user story format.
- Do not add capabilities that are not in the intent document.
- Write the output in Spanish.
```

## 3. Respuesta de la IA
Ver `docs/requirements.md` v1.0: 10 HU (36 criterios de aceptación), 11 RN, 1 PER, 6 RNF, 6 RES, más una tabla de cobertura frente a la intención.

## 4. Supuestos de la IA que el equipo debe confirmar
| # | Supuesto en los requisitos | Dónde | Aprobado | Observación |
|---|---|---|---|---|
| S1 | "Dar de baja" **no borra** el ejemplar: cambia su estado y no se puede reactivar | RN-008, HU-004 | [x] | |
| S2 | La fecha prevista debe ser **estrictamente** posterior a hoy (no se presta para devolver el mismo día) | RN-004, HU-007-CA5 | Rechazado | Hay libros que solo se prestan por el día (p. ej. biblioteca de la U). Se permite fecha prevista = hoy → requisitos v1.1 (IA-004) |
| S3 | La búsqueda es por coincidencia parcial y sin distinguir mayúsculas (no se especificó qué pasa con las tildes) | HU-006-CA1 | [x] | |
| S4 | Formato de fecha DD/MM/AAAA | RNF-006 | [x] | |
| S5 | Si el archivo está dañado, la app termina sin modificarlo (en vez de arrancar vacía) | RNF-003 | [x] | |
| S6 | Los ejemplares dados de baja **sí** aparecen en el listado, con su estado | HU-005-CA1 | [x] | |
| S7 | La devolución se registra con el código del ejemplar | HU-008 | [x] | |

## 5. Revisión crítica del equipo (criterios del taller)
| Verificar | Aprobado | Observación |
|---|---|---|
| **Claridad:** cada HU y cada regla se entiende sin ambigüedad | [x] | |
| **Necesidad:** ningún requisito sobra frente a `intent.md` | [x] | |
| **Consistencia:** no hay contradicciones entre HU, RN y RNF | [x] | |
| **Verificabilidad:** cada criterio de aceptación se puede probar | [x] | |
| **Necesidad vs. decisión técnica:** ningún requisito impone tecnología. Revisar RNF-001 ("guardar antes de confirmar") y RNF-005 ("menú numerado"), que rozan el diseño | [x] | |
| **Duplicaciones:** no hay reglas repetidas entre HU y RN | [x] | |

## 6. Cambios solicitados por el equipo durante la revisión
| # | Cambio | Origen | Resultado |
|---|---|---|---|
| C1 | Permitir préstamos por el día (fecha prevista = hoy) | Rechazo de S2 | Requisitos v1.1 · IA-004 |
| C2 | Ejemplares de **solo consulta en sala** que no se prestan | Conocimiento del equipo sobre la biblioteca de la U (no estaba en el enunciado) | Requisitos v1.2 · intent v1.2 · DEC-010 |

**Decisiones de C2:** la modalidad es **por ejemplar** y se puede cambiar solo si el ejemplar está *Disponible*.

**Estado:** [x] Aprobado por el equipo
