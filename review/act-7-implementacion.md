# Actividad 7 · Implementación controlada

Base aprobada de las actividades 0 a 6: `ea5984e01dfba2cd7cb73bded6fe8f5f6a8188ca`. La implementación se validó localmente con Temurin 17.0.21.1, Maven Wrapper 3.3.2 y Apache Maven 3.9.9. Cada tarea ejecutó la suite acumulada desde una compilación limpia. La revisión por otro integrante queda pendiente.

## Resultados

Se ejecutaron los **81 IDs del plan** en **90 invocaciones JUnit** (incluye nueve invocaciones de TEST-004 y ProyectoTest). Todas pasaron, con cero fallos, errores u omisiones. Se verificaron el JAR inicial, la inclusión de Gson y la ejecución del JAR final con persistencia entre procesos usando datos temporales.

| Tarea | Casos incorporados | Ejecuciones acumuladas | Evidencia |
|---|---|---:|---|
| TASK-001 | ProyectoTest | 1 | [Salida Maven](actividad-7/TASK-001.txt) |
| TASK-002 | TEST-010, TEST-050, TEST-051, TEST-052, TEST-053 | 6 | [Salida Maven](actividad-7/TASK-002.txt) |
| TASK-003 | TEST-054 | 7 | [Salida Maven](actividad-7/TASK-003.txt) |
| TASK-004 | TEST-059, TEST-060, TEST-061, TEST-062, TEST-063, TEST-064, TEST-065, TEST-073 | 15 | [Salida Maven](actividad-7/TASK-004.txt) |
| TASK-005 | TEST-001, TEST-002, TEST-003, TEST-004, TEST-005, TEST-006, TEST-007, TEST-008, TEST-009, TEST-067, TEST-068 | 34 | [Salida Maven](actividad-7/TASK-005.txt) |
| TASK-006 | TEST-011, TEST-012, TEST-013, TEST-014, TEST-015, TEST-016, TEST-017, TEST-018, TEST-019, TEST-020, TEST-021, TEST-022, TEST-023, TEST-024, TEST-069, TEST-070 | 50 | [Salida Maven](actividad-7/TASK-006.txt) |
| TASK-007 | TEST-025, TEST-026, TEST-027, TEST-028, TEST-029, TEST-030, TEST-031 | 57 | [Salida Maven](actividad-7/TASK-007.txt) |
| TASK-008 | TEST-032, TEST-033, TEST-034, TEST-035, TEST-036, TEST-037, TEST-038, TEST-039, TEST-071, TEST-076 | 67 | [Salida Maven](actividad-7/TASK-008.txt) |
| TASK-009 | TEST-040, TEST-041, TEST-042, TEST-043, TEST-072, TEST-077 | 73 | [Salida Maven](actividad-7/TASK-009.txt) |
| TASK-010 | TEST-044, TEST-045, TEST-046, TEST-047, TEST-048, TEST-049 | 79 | [Salida Maven](actividad-7/TASK-010.txt) |
| TASK-011 | TEST-055, TEST-056, TEST-057, TEST-058 | 83 | [Salida Maven](actividad-7/TASK-011.txt) |
| TASK-012 | TEST-066, TEST-074, TEST-075, TEST-078, TEST-079, TEST-080, TEST-081 | 90 | [Salida Maven](actividad-7/TASK-012.txt) |

## Alcance y trazabilidad

Los archivos de pruebas y los registros por tarea completan la evidencia requerida por el plan de pruebas aprobado. Los requisitos, el diseño y los casos del plan se conservaron. [Matriz de trazabilidad](../docs/traceability.md).

Cada rama `act-7-task-NNN` corresponde a una tarea. La primera parte de `main` y las siguientes de la rama anterior para que cada PR muestre su propio incremento. La revisión manual de PER-001 y de la legibilidad de los mensajes corresponde a la Actividad 8.
