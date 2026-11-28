# Actividad 4 — Proceso con la IA (Diseño técnico)

**Referencia:** Iroko (2026), cap. 3, sec. 3.4. **IA utilizada:** Claude. **Resultado:** `docs/technical-spec.md` v1.0.

## 1. Decisiones previas del equipo
| # | Pregunta | Respuesta del equipo | DEC |
|---|---|---|---|
| Q1 | ¿Herramienta de construcción y ubicación de las pruebas? | Maven, con código en `src/` y pruebas en `tests/` | DEC-001 |
| Q2 | ¿Formato del archivo de datos? | JSON con Gson | DEC-013 |
| Q3 | ¿Versión de Java? | Java 17 | DEC-014 |

## 2. Prompt enviado
La sección 3.4 no trae un prompt numerado. Se redactó uno con las áreas de su tabla y lo que pide el taller:
```
Using the approved requirements and product specification below, propose a simple technical design.
Requirements: [docs/requirements.md v1.3]   Product spec: [docs/product-spec.md v1.0]
Fixed decisions: Java 17, Maven (sources in src/, tests in tests/java), JUnit 5, one local JSON
file with Gson.
Return: components or classes and their responsibilities, data model (entities, fields,
relationships, constraints), service interfaces, validation rules (where and how each business
rule is checked), error handling (including file read/write failures), and the main design
trade-offs with the alternatives you discarded.
Keep it simple: no extra layers, frameworks or dependencies. Do not write implementation code.
Write the output in Spanish.
```

## 3. Respuesta de la IA
`docs/technical-spec.md`: arquitectura en 4 capas, 20 tipos Java (clases, interfaces y enums), modelo de 3 entidades, 14 métodos de servicio, tabla de validaciones, jerarquía de 4 excepciones y alternativas consideradas.

## 4. Decisiones de diseño que el equipo debe confirmar
| # | Propuesta de la IA | Dónde | Aprobado | Observación |
|---|---|---|---|---|
| D1 | Arquitectura en 4 capas: consola, servicio, persistencia, modelo | Sec. 2 · DEC-015 | [x] | |
| D2 | El estado `PRESTADO` se guarda en el ejemplar, y al cargar se verifica que coincida con los préstamos activos | Sec. 4 · DEC-016 | [x] | |
| D3 | Si falla el guardado, el servicio deshace solo el cambio de esa operación | Sec. 7 · DEC-017 | [x] | |
| D4 | `Reloj` como interfaz, para probar fechas sin depender del día real | Sec. 2 y 8 | [x] | |
| D5 | Archivo en `datos/biblioteca.json`, fechas ISO en el archivo y DD/MM/AAAA en consola | Sec. 4 | [x] | |
| D6 | Los identificadores distinguen mayúsculas (`L-01` es distinto de `l-01`) y los textos se guardan sin espacios al inicio ni al final | Sec. 6 | [x] | |
| D7 | Paquete raíz `co.edu.unal.biblioteca` | Sec. 3 | [x] | |

## 5. Revisión crítica del equipo (criterios del taller)
| Verificar | Aprobado | Observación |
|---|---|---|
| Cada CU tiene un componente responsable (sec. 9) | [x] | |
| Cada RN tiene un punto de validación definido (sec. 6) | [x] | |
| Cada excepción de los CU tiene un tipo de error y un mensaje (sec. 7) | [x] | |
| RNF-001 a RNF-007 tienen una decisión técnica que los cumple | [x] | |
| El diseño no agrega funciones, capas ni dependencias innecesarias | [x] | |
| Las decisiones están justificadas (sec. 10 y `decisions.md`) | [x] | |

**Estado:** [x] Aprobado por el equipo
