# Matriz de trazabilidad

| Requisito (HU/RN/RNF) | Caso de uso | Tarea | Prueba | Componente | Estado |
|---|---|---|---|---|---|
| HU-001 · Registrar libro | CU-001 | TASK-005 | TEST-001, TEST-002, TEST-004, TEST-076, TEST-079 | CatalogoServicio | Pendiente |
| HU-002 · Editar libro | CU-002 | TASK-005 | TEST-006 a TEST-010 | CatalogoServicio | Pendiente |
| HU-003 · Registrar ejemplar | CU-003 | TASK-006 | TEST-011 a TEST-016, TEST-076, TEST-079 | CatalogoServicio | Pendiente |
| HU-004 · Dar de baja ejemplar | CU-004 | TASK-006 | TEST-017 a TEST-020 | CatalogoServicio | Pendiente |
| HU-011 · Cambiar modalidad de un ejemplar | CU-004 | TASK-006 | TEST-021 a TEST-024 | CatalogoServicio | Pendiente |
| HU-005 · Listar catálogo | CU-005 | TASK-007 | TEST-025 a TEST-027, TEST-081 | CatalogoServicio | Pendiente |
| HU-006 · Buscar libros | CU-005 | TASK-007 | TEST-028 a TEST-031 | CatalogoServicio | Pendiente |
| HU-007 · Registrar préstamo | CU-006 | TASK-008 | TEST-032 a TEST-039, TEST-043, TEST-056, TEST-076, TEST-079, TEST-080 | PrestamoServicio | Pendiente |
| HU-008 · Registrar devolución | CU-007 | TASK-009 | TEST-040 a TEST-043, TEST-077 | PrestamoServicio | Pendiente |
| HU-009 · Consultar préstamos activos | CU-008 | TASK-010 | TEST-044, TEST-045, TEST-079 | PrestamoServicio | Pendiente |
| HU-010 · Consultar préstamos vencidos | CU-008 | TASK-002, TASK-010 | TEST-046 a TEST-049 | PrestamoServicio, Prestamo | Pendiente |
| RN-001 | CU-006, CU-007 | TASK-008, TASK-009 | TEST-033, TEST-043 | PrestamoServicio | Pendiente |
| RN-002 | CU-006 | TASK-008 | TEST-026, TEST-032, TEST-034, TEST-038 | PrestamoServicio | Pendiente |
| RN-003 | CU-006, CU-007 | TASK-003, TASK-008, TASK-009 | TEST-032, TEST-040 | PrestamoServicio, Reloj | Pendiente |
| RN-004 | CU-006 | TASK-008 | TEST-036, TEST-037 | PrestamoServicio | Pendiente |
| RN-005 | CU-008 | TASK-002, TASK-010 | TEST-046 a TEST-048, TEST-050 a TEST-052 | Prestamo, Reloj | Pendiente |
| RN-006 | CU-001, CU-003 | TASK-005, TASK-006 | TEST-001 a TEST-003, TEST-014 | CatalogoServicio | Pendiente |
| RN-007 | CU-002 | TASK-002, TASK-005 | TEST-010 | Libro, Ejemplar | Pendiente |
| RN-008 | CU-004 | TASK-006 | TEST-017 a TEST-019 | CatalogoServicio | Pendiente |
| RN-009 | CU-003, CU-004, CU-005 | TASK-002 | TEST-053 | EstadoEjemplar | Pendiente |
| RN-010 | CU-003 | TASK-006 | TEST-011, TEST-013 | CatalogoServicio | Pendiente |
| RN-011 | CU-001, CU-002, CU-003, CU-006 | TASK-005, TASK-006, TASK-008 | TEST-004, TEST-005, TEST-015, TEST-039 | CatalogoServicio, PrestamoServicio | Pendiente |
| RN-012 | CU-003, CU-004, CU-005, CU-006 | TASK-002, TASK-006, TASK-008 | TEST-012, TEST-016, TEST-021, TEST-022, TEST-038, TEST-053 | Modalidad, CatalogoServicio, PrestamoServicio | Pendiente |
| PER-001 | Todos | TASK-012 | Revisión manual (`tests/test-plan.md` sec. 7) | App | Pendiente |
| RNF-001 | CU-009 y todos los que modifican datos | TASK-004 a TASK-009, TASK-012 | TEST-060, TEST-076, TEST-077 | RepositorioJson, servicios | Pendiente |
| RNF-002 | CU-009 | TASK-004, TASK-012 | TEST-059, TEST-078 | RepositorioJson | Pendiente |
| RNF-003 | CU-009 | TASK-004, TASK-012 | TEST-062 a TEST-066 | RepositorioJson, App | Pendiente |
| RNF-004 | Todos | TASK-003, TASK-011, TASK-012 | TEST-057, TEST-074, TEST-075 | MenuConsola, LectorEntrada | Pendiente |
| RNF-005 | CU-009 y todos | TASK-003, TASK-012 | TEST-054, TEST-079 a TEST-081 | MenuConsola | Pendiente |
| RNF-006 | CU-006, CU-008 | TASK-011, TASK-012 | TEST-055, TEST-056, TEST-058, TEST-061, TEST-079 | LectorEntrada | Pendiente |
| RNF-007 | Todos los que modifican datos | TASK-005, TASK-006, TASK-008, TASK-009 | TEST-067 a TEST-073 | servicios, RepositorioJson | Pendiente |

> Columnas CU (Act. 3), Tarea (Act. 5), Prueba (Act. 6) y Componente (Act. 4/7) se completan en cada fase.
