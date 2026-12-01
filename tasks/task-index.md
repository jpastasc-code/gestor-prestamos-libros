# Índice de tareas

> Actividad 5 · Prompt 3.2 (Iroko, 2026, cap. 3, sec. 3.5). Entrada: `docs/technical-spec.md` v1.0 y `docs/requirements.md` v1.3. Proceso y revisión: `review/act-5-tareas.md`.
> **Versión:** 1.2 · **Estado:** TASK-013 pendiente de revisión del equipo. La versión 1.1 fue aprobada.

Orden de implementación: cada tarea solo depende de tareas anteriores. Una tarea por rama (`act-7-task-NNN`) y por sesión con la IA (Prompt 3.3).

| Orden | Tarea | Requisitos | CU | Depende de | Estado |
|---|---|---|---|---|---|
| 1 | [TASK-001](TASK-001.md) · Proyecto Maven, wrapper y punto de entrada | RES-001, RES-002 · DEC-001, DEC-013, DEC-014 | — | Ninguna | Verificada localmente |
| 2 | [TASK-002](TASK-002.md) · Modelo de datos | RN-005, RN-007, RN-009, RN-012 · DEC-016 | Todos | TASK-001 | Verificada localmente |
| 3 | [TASK-003](TASK-003.md) · Excepciones y reloj | RN-003, RNF-004, RNF-005 · `technical-spec.md` sec. 7 y 8 | Todos | TASK-001 | Verificada localmente |
| 4 | [TASK-004](TASK-004.md) · Persistencia en JSON | RNF-001, RNF-002, RNF-003 · DEC-013, DEC-016, DEC-017 | CU-009 | TASK-002, TASK-003 | Verificada localmente |
| 5 | [TASK-005](TASK-005.md) · Registrar y editar libros | HU-001, HU-002, RN-006, RN-007, RN-011, RNF-001, RNF-007 · DEC-017 | CU-001, CU-002 | TASK-002, TASK-003, TASK-004 | Verificada localmente |
| 6 | [TASK-006](TASK-006.md) · Gestionar ejemplares | HU-003, HU-004, HU-011, RN-006, RN-008, RN-010, RN-011, RN-012, RNF-007 | CU-003, CU-004 | TASK-005 | Verificada localmente |
| 7 | [TASK-007](TASK-007.md) · Listar y buscar en el catálogo | HU-005, HU-006 · DEC-009, DEC-012 | CU-005 | TASK-006 | Verificada localmente |
| 8 | [TASK-008](TASK-008.md) · Registrar préstamo | HU-007, RN-001, RN-002, RN-003, RN-004, RN-011, RN-012, RNF-001, RNF-007 | CU-006 | TASK-006 | Verificada localmente |
| 9 | [TASK-009](TASK-009.md) · Registrar devolución | HU-008, RN-001, RN-003, RNF-001, RNF-007 | CU-007 | TASK-008 | Verificada localmente |
| 10 | [TASK-010](TASK-010.md) · Consultar préstamos activos y vencidos | HU-009, HU-010, RN-005 · DEC-012 | CU-008 | TASK-009 | Verificada localmente |
| 11 | [TASK-011](TASK-011.md) · Lectura de entradas por consola | RNF-004, RNF-006, HU-007-CA6 | Todos | TASK-003 | Verificada localmente |
| 12 | [TASK-012](TASK-012.md) · Menú de consola y arranque | PER-001, RNF-001, RNF-002, RNF-003, RNF-004, RNF-005, RNF-006, CU-009 | CU-001 a CU-009 | TASK-007, TASK-010, TASK-011 | Verificada localmente |
| 13 | [TASK-013](TASK-013.md) · Limitar préstamos activos por estudiante | HU-007-CA10, RN-013 · DEC-018 | CU-006 | TASK-008, TASK-009, TASK-012 | Verificada localmente |

## Dependencias

```
TASK-001 ─┬─ TASK-002 ─┐
          ├─ TASK-003 ─┼─ TASK-004 ── TASK-005 ── TASK-006 ─┬─ TASK-007 ──────────────────────┐
          │            │                                    └─ TASK-008 ── TASK-009 ── TASK-010 ┼─ TASK-012
          │            └─ TASK-011 ──────────────────────────────────────────────────────────────┘
```

TASK-002, TASK-003 y TASK-011 se pueden hacer en paralelo, igual que TASK-007 y la cadena TASK-008 a TASK-010.

## Cobertura de requisitos

| Requisito | Tareas |
|---|---|
| HU-001 | TASK-005 |
| HU-002 | TASK-005 |
| HU-003 | TASK-006 |
| HU-004 | TASK-006 |
| HU-005 | TASK-007, TASK-012 |
| HU-006 | TASK-007 |
| HU-007 | TASK-008, TASK-011, TASK-013 |
| HU-008 | TASK-009 |
| HU-009 | TASK-010, TASK-012 |
| HU-010 | TASK-002, TASK-010 |
| HU-011 | TASK-006 |
| RN-001 | TASK-008, TASK-009 |
| RN-002 | TASK-008 |
| RN-003 | TASK-003, TASK-008, TASK-009 |
| RN-004 | TASK-008 |
| RN-005 | TASK-002, TASK-010 |
| RN-006 | TASK-005, TASK-006 |
| RN-007 | TASK-002, TASK-005 |
| RN-008 | TASK-006 |
| RN-009 | TASK-002 |
| RN-010 | TASK-006 |
| RN-011 | TASK-005, TASK-006, TASK-008 |
| RN-012 | TASK-002, TASK-006, TASK-008 |
| RN-013 | TASK-013 |
| RNF-001 | TASK-004, TASK-005, TASK-006, TASK-008, TASK-009, TASK-012 |
| RNF-002 | TASK-004, TASK-012 |
| RNF-003 | TASK-004, TASK-012 |
| RNF-004 | TASK-003, TASK-011, TASK-012 |
| RNF-005 | TASK-003, TASK-012 |
| RNF-006 | TASK-011, TASK-012 |
| RNF-007 | TASK-005, TASK-006, TASK-008, TASK-009 |
| PER-001 | TASK-012 |

## Historial de versiones
| Versión | Fecha | Cambio |
|---|---|---|
| 1.0 | 29/11/2026 | Plan inicial (Prompt 3.2) |
| 1.1 | 30/11/2026 | Revisión del equipo (H1 a H5): Maven Wrapper y JAR con dependencias en TASK-001; constructor y origen de `buscarEjemplar` en TASK-008; RNF-001 incluye TASK-006 (IA-011) |
| 1.2 | 30/11/2026 | Actividad 9: TASK-013 tras completar los servicios de préstamo, devolución y arranque |
