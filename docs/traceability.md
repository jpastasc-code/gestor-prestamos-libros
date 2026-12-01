# Matriz de trazabilidad

| Requisito (HU/RN/RNF) | Caso de uso | Tarea | Prueba | Componente | Estado |
|---|---|---|---|---|---|
| HU-001 · Registrar libro | CU-001 | TASK-005 | TEST-001, TEST-002, TEST-004, TEST-076, TEST-079 | CatalogoServicio | Verificada por pruebas automatizadas |
| HU-002 · Editar libro | CU-002 | TASK-005 | TEST-006 a TEST-010 | CatalogoServicio | Verificada por pruebas automatizadas |
| HU-003 · Registrar ejemplar | CU-003 | TASK-006 | TEST-011 a TEST-016, TEST-076, TEST-079 | CatalogoServicio | Verificada por pruebas automatizadas |
| HU-004 · Dar de baja ejemplar | CU-004 | TASK-006 | TEST-017 a TEST-020 | CatalogoServicio | Verificada por pruebas automatizadas |
| HU-011 · Cambiar modalidad de un ejemplar | CU-004 | TASK-006 | TEST-021 a TEST-024 | CatalogoServicio | Verificada por pruebas automatizadas |
| HU-005 · Listar catálogo | CU-005 | TASK-007 | TEST-025 a TEST-027, TEST-081 | CatalogoServicio | Verificada por pruebas automatizadas |
| HU-006 · Buscar libros | CU-005 | TASK-007 | TEST-028 a TEST-031 | CatalogoServicio | Verificada por pruebas automatizadas |
| HU-007 · Registrar préstamo | CU-006 | TASK-008, TASK-013 | TEST-032 a TEST-039, TEST-043, TEST-056, TEST-076, TEST-079, TEST-080, TEST-082, TEST-083, TEST-087 | PrestamoServicio | Casos previos y nuevos verificados por pruebas automatizadas |
| HU-008 · Registrar devolución | CU-007 | TASK-009 | TEST-040 a TEST-043, TEST-077 | PrestamoServicio | Verificada por pruebas automatizadas |
| HU-009 · Consultar préstamos activos | CU-008 | TASK-010 | TEST-044, TEST-045, TEST-079 | PrestamoServicio | Verificada por pruebas automatizadas |
| HU-010 · Consultar préstamos vencidos | CU-008 | TASK-002, TASK-010 | TEST-046 a TEST-049 | PrestamoServicio, Prestamo | Verificada por pruebas automatizadas |
| RN-001 | CU-006, CU-007 | TASK-008, TASK-009 | TEST-033, TEST-043 | PrestamoServicio | Verificada por pruebas automatizadas |
| RN-002 | CU-006 | TASK-008 | TEST-026, TEST-032, TEST-034, TEST-038 | PrestamoServicio | Verificada por pruebas automatizadas |
| RN-003 | CU-006, CU-007 | TASK-003, TASK-008, TASK-009 | TEST-032, TEST-040 | PrestamoServicio, Reloj | Verificada por pruebas automatizadas |
| RN-004 | CU-006 | TASK-008 | TEST-036, TEST-037 | PrestamoServicio | Verificada por pruebas automatizadas |
| RN-005 | CU-008 | TASK-002, TASK-010 | TEST-046 a TEST-048, TEST-050 a TEST-052 | Prestamo, Reloj | Verificada por pruebas automatizadas |
| RN-006 | CU-001, CU-003 | TASK-005, TASK-006 | TEST-001 a TEST-003, TEST-014 | CatalogoServicio | Verificada por pruebas automatizadas |
| RN-007 | CU-002 | TASK-002, TASK-005 | TEST-010 | Libro, Ejemplar | Verificada por pruebas automatizadas |
| RN-008 | CU-004 | TASK-006 | TEST-017 a TEST-019 | CatalogoServicio | Verificada por pruebas automatizadas |
| RN-009 | CU-003, CU-004, CU-005 | TASK-002 | TEST-053 | EstadoEjemplar | Verificada por pruebas automatizadas |
| RN-010 | CU-003 | TASK-006 | TEST-011, TEST-013 | CatalogoServicio | Verificada por pruebas automatizadas |
| RN-011 | CU-001, CU-002, CU-003, CU-006 | TASK-005, TASK-006, TASK-008 | TEST-004, TEST-005, TEST-015, TEST-039 | CatalogoServicio, PrestamoServicio | Verificada por pruebas automatizadas |
| RN-012 | CU-003, CU-004, CU-005, CU-006 | TASK-002, TASK-006, TASK-008 | TEST-012, TEST-016, TEST-021, TEST-022, TEST-038, TEST-053 | Modalidad, CatalogoServicio, PrestamoServicio | Verificada por pruebas automatizadas |
| RN-013 · Máximo de tres préstamos activos por estudiante | CU-006 | TASK-013 | TEST-082 a TEST-087 | PrestamoServicio, MenuConsola | Verificada por pruebas automatizadas y recorrido del JAR |
| PER-001 | Todos | TASK-012 | Revisión manual (`tests/test-plan.md` sec. 7) | App | Verificada en el recorrido de la Actividad 8 |
| RNF-001 | CU-009 y todos los que modifican datos | TASK-004 a TASK-009, TASK-012 | TEST-060, TEST-076, TEST-077 | RepositorioJson, servicios | Verificada por pruebas automatizadas |
| RNF-002 | CU-009 | TASK-004, TASK-012 | TEST-059, TEST-078 | RepositorioJson | Verificada por pruebas automatizadas |
| RNF-003 | CU-009 | TASK-004, TASK-012 | TEST-062 a TEST-066 | RepositorioJson, App | Verificada por pruebas automatizadas |
| RNF-004 | Todos | TASK-003, TASK-011, TASK-012 | TEST-057, TEST-074, TEST-075 | MenuConsola, LectorEntrada | Verificada por pruebas automatizadas |
| RNF-005 | CU-009 y todos | TASK-003, TASK-012 | TEST-054, TEST-079 a TEST-081 | MenuConsola | Pruebas y lectura del recorrido de la Actividad 8 completadas |
| RNF-006 | CU-006, CU-008 | TASK-011, TASK-012 | TEST-055, TEST-056, TEST-058, TEST-061, TEST-079 | LectorEntrada | Casos del plan superados. Formato de año pendiente (H2) |
| RNF-007 | Todos los que modifican datos | TASK-005, TASK-006, TASK-008, TASK-009 | TEST-067 a TEST-073 | servicios, RepositorioJson | Verificada por pruebas automatizadas |

> Columnas CU (Act. 3), Tarea (Act. 5), Prueba (Act. 6) y Componente (Act. 4/7) se completan en cada fase.

## Evidencia de la Actividad 7

Las 81 identificaciones TEST del plan se ejecutaron satisfactoriamente. PER-001 y el juicio de legibilidad de RNF-005 conservan la revisión manual prevista en la sección 7 del plan de pruebas. [Resultados por tarea](../review/act-7-implementacion.md).

## Evidencia de la Actividad 8

La revisión volvió a ejecutar los 81 casos del plan y contrastó PER-001 y RNF-005 con el recorrido del JAR. El hallazgo H2 especifica el borde de RNF-006 pendiente. [Informe, hallazgos y evidencia](../review/act-8-revision.md).

## Evidencia de la Actividad 9

Los 87 casos del plan actualizado se ejecutaron satisfactoriamente (96 invocaciones JUnit). [Resultados y comprobación de compatibilidad](../ops/maintenance-notes.md).
