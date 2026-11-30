# Matriz de trazabilidad

| Requisito (HU/RN/RNF) | Caso de uso | Tarea | Prueba | Componente | Estado |
|---|---|---|---|---|---|
| HU-001 · Registrar libro | CU-001 | TASK-005 | | CatalogoServicio | Pendiente |
| HU-002 · Editar libro | CU-002 | TASK-005 | | CatalogoServicio | Pendiente |
| HU-003 · Registrar ejemplar | CU-003 | TASK-006 | | CatalogoServicio | Pendiente |
| HU-004 · Dar de baja ejemplar | CU-004 | TASK-006 | | CatalogoServicio | Pendiente |
| HU-011 · Cambiar modalidad de un ejemplar | CU-004 | TASK-006 | | CatalogoServicio | Pendiente |
| HU-005 · Listar catálogo | CU-005 | TASK-007 | | CatalogoServicio | Pendiente |
| HU-006 · Buscar libros | CU-005 | TASK-007 | | CatalogoServicio | Pendiente |
| HU-007 · Registrar préstamo | CU-006 | TASK-008 | | PrestamoServicio | Pendiente |
| HU-008 · Registrar devolución | CU-007 | TASK-009 | | PrestamoServicio | Pendiente |
| HU-009 · Consultar préstamos activos | CU-008 | TASK-010 | | PrestamoServicio | Pendiente |
| HU-010 · Consultar préstamos vencidos | CU-008 | TASK-002, TASK-010 | | PrestamoServicio, Prestamo | Pendiente |
| RN-001 | CU-006, CU-007 | TASK-008, TASK-009 | | PrestamoServicio | Pendiente |
| RN-002 | CU-006 | TASK-008 | | PrestamoServicio | Pendiente |
| RN-003 | CU-006, CU-007 | TASK-003, TASK-008, TASK-009 | | PrestamoServicio, Reloj | Pendiente |
| RN-004 | CU-006 | TASK-008 | | PrestamoServicio | Pendiente |
| RN-005 | CU-008 | TASK-002, TASK-010 | | Prestamo, Reloj | Pendiente |
| RN-006 | CU-001, CU-003 | TASK-005, TASK-006 | | CatalogoServicio | Pendiente |
| RN-007 | CU-002 | TASK-002, TASK-005 | | Libro, Ejemplar | Pendiente |
| RN-008 | CU-004 | TASK-006 | | CatalogoServicio | Pendiente |
| RN-009 | CU-003, CU-004, CU-005 | TASK-002 | | EstadoEjemplar | Pendiente |
| RN-010 | CU-003 | TASK-006 | | CatalogoServicio | Pendiente |
| RN-011 | CU-001, CU-002, CU-003, CU-006 | TASK-005, TASK-006, TASK-008 | | CatalogoServicio, PrestamoServicio | Pendiente |
| RN-012 | CU-003, CU-004, CU-005, CU-006 | TASK-002, TASK-006, TASK-008 | | Modalidad, CatalogoServicio, PrestamoServicio | Pendiente |
| PER-001 | Todos | TASK-012 | | App | Pendiente |
| RNF-001 | CU-009 y todos los que modifican datos | TASK-004 a TASK-009, TASK-012 | | RepositorioJson, servicios | Pendiente |
| RNF-002 | CU-009 | TASK-004, TASK-012 | | RepositorioJson | Pendiente |
| RNF-003 | CU-009 | TASK-004, TASK-012 | | RepositorioJson, App | Pendiente |
| RNF-004 | Todos | TASK-003, TASK-011, TASK-012 | | MenuConsola, LectorEntrada | Pendiente |
| RNF-005 | CU-009 y todos | TASK-003, TASK-012 | | MenuConsola | Pendiente |
| RNF-006 | CU-006, CU-008 | TASK-011, TASK-012 | | LectorEntrada | Pendiente |
| RNF-007 | Todos los que modifican datos | TASK-005, TASK-006, TASK-008, TASK-009 | | servicios, RepositorioJson | Pendiente |

> Columnas CU (Act. 3), Tarea (Act. 5), Prueba (Act. 6) y Componente (Act. 4/7) se completan en cada fase.
