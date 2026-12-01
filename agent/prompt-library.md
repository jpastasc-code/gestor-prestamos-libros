# Biblioteca de prompts

Prompts del libro (Iroko, 2026) usados en el taller. Se copian tal cual y se rellenan los `[ ]`.

| Prompt | Nombre | Actividad | Estado |
|---|---|---|---|
| 4.4 | Generate a workspace plan | 0 | Usado (IA-001) |
| 4.3 | Improve an agent instruction file | 0 | Usado (IA-002) |
| 2.1 | Clarify a raw idea | 1 | Usado |
| 2.2 | Improve a problem statement | 1 | Usado |
| 2.3 | Translate business need into software direction | 1 | Usado |
| 2.4 | Create an Engineering Intent Document | 1 | Usado |
| 3.1 | Draft requirements from intent | 2 | Usado |
| — | Product specification (redactado por el equipo; la sec. 3.3 no trae prompt) | 3 | Usado |
| — | Technical design (redactado por el equipo; la sec. 3.4 no trae prompt) | 4 | Usado |
| 3.2 | Turn a spec into tasks | 5 | Usado |
| — | Test planning (redactado por el equipo; la sec. 3.6 no trae prompt) | 6 | Usado |
| 3.3 | Implement one controlled task | 7 | Usado (IA-013) |
| 3.4 | Stage gate review | 8 | Adaptado y aplicado según el enunciado |

---

## Prompt 4.4 — Generate a workspace plan
```
I am starting a new spec-driven AI engineering project.
Project idea: [describe idea]
Create a local workspace plan using docs, tasks, tests, src, review, agent, and ops. For each
folder, list the first files I should create and what each file should contain. Keep everything
self-contained inside the book workflow.
```

## Prompt 4.3 — Improve an agent instruction file
```
Review this agent instruction file for a beginner spec-driven AI engineering project.
Instruction file: [paste AGENT.md]
Find vague rules, missing boundaries, missing test expectations, and anything that could allow
the assistant to make uncontrolled changes. Return a cleaner version.
```

## Prompt 2.1 — Clarify a raw idea
```
You are helping me clarify a raw software idea before writing requirements.
Idea: [paste the idea here]
Ask me the smallest set of questions needed to identify the problem, users, goals, constraints,
and scope boundaries. Do not design the solution yet.
```

## Prompt 2.2 — Improve a problem statement
```
Rewrite this vague software request as a clear problem statement.
Request: [paste request]
Use this structure: affected user, current difficulty, consequence, desired improvement. Keep it
specific and do not invent features.
```

## Prompt 2.3 — Translate business need into software direction
```
Convert this business need into software direction.
Business need: [paste need]
Return: primary users, main capabilities, key data, quality expectations, and what should be
excluded from the first version.
```

## Prompt 2.4 — Create an Engineering Intent Document
```
Use the information below to draft an Engineering Intent Document.
Project idea: [paste idea]
Known users: [paste users]
Known business need: [paste business need]
Known constraints: [paste constraints]
Return a concise document with: problem statement, users, goals, core capabilities, out of scope,
constraints, risks, and success criteria.
```

## Prompt 3.2 — Turn a spec into tasks
```
Use the technical specification below to create an ordered task plan.
Technical specification: [paste spec]
Each task must include: task ID, goal, related requirement, expected output, acceptance check,
and do-not-change boundaries. Keep each task small enough to review.
```
Texto enviado en la Actividad 5, con lo que agrega el taller: `review/act-5-tareas.md`, sección 2.

## Prompt 3.3 — Implement one controlled task
```
Implement only this task.
Task: [paste task]
Related requirement: [paste requirement]
Relevant design notes: [paste design notes]
Expected tests or checks: [paste tests]
Boundaries: Do not change unrelated files, do not add unrequested features, and explain any
assumption before applying it.
```

## Prompt 3.1 — Draft requirements from intent
```
Use this Engineering Intent Document to draft clear software requirements.
Intent: [paste intent document]
Return functional requirements, non-functional requirements, business rules, permissions,
constraints, and acceptance criteria. Do not choose implementation tools yet.
```
Instrucciones adicionales del taller: ver `review/act-2-requisitos.md`, sección 2.

## Prompt de la Actividad 3 — Product specification (propio)
Ver texto completo en `review/act-3-producto.md`, sección 1.

## Prompt de la Actividad 4 — Technical design (propio)
Ver texto completo en `review/act-4-diseno.md`, sección 2.

## Prompt de la Actividad 6 — Test planning (propio)
Ver texto completo en `review/act-6-pruebas.md`, sección 2.

## Actividad 8 · Stage gate review

Adaptación del Prompt 3.4 a partir del enunciado del taller (p. 4). El texto original del libro no estaba disponible para cotejo.

```
Revisa la versión integrada del gestor de préstamos. Usa la intención, los requisitos v1.3,
la especificación de producto, el diseño técnico, los planes de tareas y de pruebas, el código
y la evidencia de ejecución. Contrasta requisitos, diseño y alcance con los resultados reales.
Comprueba el estado de Git y qué código llegó a main. Identifica discrepancias, riesgos y
comprobaciones pendientes. Entrega un informe breve y una guía reproducible de ejecución local.
```
