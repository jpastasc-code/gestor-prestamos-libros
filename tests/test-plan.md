# Plan de pruebas

> Actividad 6 (Iroko, 2026, cap. 3, sec. 3.6). Entradas: `docs/requirements.md` v1.3, `docs/product-spec.md` v1.0 y `tasks/` v1.1. Proceso y revisión: `review/act-6-pruebas.md`.
> **Versión:** 1.2 · **Estado:** ampliación de la Actividad 9 pendiente de revisión del equipo. La versión 1.1 fue aprobada.

## 1. Objetivo
Comprobar, antes de escribir código, cómo se verificará cada criterio de aceptación, regla de negocio y requisito no funcional. Las pruebas se escriben **desde los requisitos**, no desde el código, y la implementación (Act. 7) se acepta solo si las pasa.

## 2. Niveles y archivos
| Nivel | Archivo | Qué prueba | Casos |
|---|---|---|---|
| Aceptación | `tests/acceptance-tests.md` | Un criterio de aceptación por caso, sobre los servicios | 53 |
| Unitaria | `tests/unit-tests.md` | Modelo, excepciones, `LectorEntrada` y `RepositorioJson` por separado | 14 |
| Fallos | `tests/failure-tests.md` | Archivo dañado, fallo al guardar y entradas inválidas | 12 |
| Integración | `tests/integration-tests.md` | Servicios con el archivo real y la consola con entrada simulada | 8 |
| **Total** | | | **87** |

## 3. Entorno y herramientas
- Java 17, Maven y JUnit 5 (DEC-001, DEC-013, DEC-014). Se ejecutan con `mvnw.cmd test` (Maven Wrapper, TASK-001).
- Clases de prueba en `tests/java/co/edu/unal/biblioteca/`, en el mismo paquete que la clase probada (`servicio/CatalogoServicioTest.java`, etc.).
- Cada prueba JUnit lleva el ID en su nombre visible: `@DisplayName("TEST-031 · Rechaza prestar un ejemplar ya prestado")`. Así la salida de `mvn test` sirve como evidencia de la Act. 7.
- Las pruebas con archivos usan una carpeta temporal (`@TempDir`) y nunca tocan `datos/biblioteca.json`.
- Las pruebas de arranque no llaman a `main` (su `System.exit` cerraría las pruebas): usan `App.ejecutar(ruta, entrada, salida)`, que devuelve el código de salida (TASK-012).
- Si unos datos de partida cambian F1, deben respetar la invariante DEC-016: un ejemplar está *Prestado* si y solo si tiene un préstamo activo.

## 4. Dobles de prueba
| Doble | Reemplaza a | Uso |
|---|---|---|
| `RelojFijo` | `RelojSistema` | Devuelve siempre **01/12/2026**, para que las fechas no dependan del día en que se corren las pruebas |
| `RepositorioEnMemoria` | `RepositorioJson` | Guarda los datos en memoria y cuenta las llamadas a `guardar` (RNF-001) |
| `RepositorioQueFalla` | `RepositorioJson` | `guardar` lanza `PersistenciaException`; prueba que la operación se deshace (RNF-007) |
| Entrada simulada | Teclado | `LectorEntrada` y `MenuConsola` reciben un lector sobre un texto fijo; la salida se captura para compararla |

Los dobles viven en `tests/java/` y no forman parte del programa.

## 5. Datos de partida F1
Con el reloj fijo en **01/12/2026**. Salvo que el caso diga otra cosa, cada prueba parte de estos datos, creados de nuevo para cada prueba.

| Libro | Título | Autor |
|---|---|---|
| L-01 | Cien años de soledad | Gabriel García Márquez |
| L-02 | Rayuela | Julio Cortázar |

| Ejemplar | Libro | Estado | Modalidad |
|---|---|---|---|
| E-001 | L-01 | Disponible | Prestable |
| E-002 | L-01 | Prestado | Prestable |
| E-003 | L-01 | Disponible | Solo consulta |
| E-004 | L-02 | Dado de baja | Prestable |
| E-005 | L-02 | Prestado | Prestable |

| Ejemplar | Estudiante | Préstamo | Prevista | Devolución | Situación el 01/12/2026 |
|---|---|---|---|---|---|
| E-002 | 20231001 · Ana Ruiz | 20/11/2026 | 30/11/2026 | — | Activo y **vencido** |
| E-005 | 20231002 · Luis Pérez | 25/11/2026 | 01/12/2026 | — | Activo, vence **hoy** (no vencido) |
| E-001 | 20231003 · Marta Gil | 01/11/2026 | 10/11/2026 | 15/11/2026 | Devuelto tarde (no vencido) |

Así un mismo conjunto cubre los cuatro estados que importan para las consultas: vencido, vence hoy, devuelto tarde y disponible.

## 6. Criterios de entrada y salida
- **Entrada (para empezar una tarea en la Act. 7):** la tarea y sus pruebas están aprobadas.
- **Salida (para cerrar una tarea):** todas sus pruebas pasan con `mvnw.cmd test`, sin modificar ni eliminar pruebas para que pasen (AGENT.md, regla 7), y el resultado se registra en la tarea.
- **Salida (para la Act. 8):** las 81 pruebas pasan y cada requisito tiene al menos una prueba en verde.
- **Salida de la Actividad 9:** los seis casos nuevos y los 81 casos de regresión pasan con Maven. El cambio conserva el historial al cargar archivos anteriores.

## 7. Lo que no se automatiza
| Requisito | Por qué | Cómo se verifica |
|---|---|---|
| PER-001 (sin autenticación ni roles) | Es una ausencia: no hay nada que ejecutar | Revisión en la Act. 8: la aplicación no pide usuario ni contraseña |
| RNF-005, legibilidad de los mensajes | Las pruebas comprueban que el mensaje aparece, no que se entienda | Recorrido manual de cada opción del menú en la Act. 8 |

## 8. Pruebas por tarea
| Tarea | Pruebas |
|---|---|
| TASK-002 | TEST-010, TEST-050 a TEST-053 |
| TASK-003 | TEST-054 |
| TASK-004 | TEST-059 a TEST-065, TEST-073 |
| TASK-005 | TEST-001 a TEST-009, TEST-067, TEST-068 |
| TASK-006 | TEST-011 a TEST-024, TEST-069, TEST-070 |
| TASK-007 | TEST-025 a TEST-031 |
| TASK-008 | TEST-032 a TEST-039, TEST-071, TEST-076 |
| TASK-009 | TEST-040 a TEST-043, TEST-072, TEST-077 |
| TASK-010 | TEST-044 a TEST-049 |
| TASK-011 | TEST-055 a TEST-058 |
| TASK-012 | TEST-066, TEST-074, TEST-075, TEST-078 a TEST-081 |
| TASK-013 | TEST-082 a TEST-087 |

## 9. Pruebas por requisito

| Requisito | Pruebas |
|---|---|
| HU-001 | TEST-001, TEST-002, TEST-004, TEST-076, TEST-079 |
| HU-002 | TEST-006 a TEST-010 |
| HU-003 | TEST-011 a TEST-016, TEST-076, TEST-079 |
| HU-004 | TEST-017 a TEST-020 |
| HU-005 | TEST-025 a TEST-027, TEST-081 |
| HU-006 | TEST-028 a TEST-031 |
| HU-007 | TEST-032 a TEST-039, TEST-043, TEST-056, TEST-076, TEST-079, TEST-080, TEST-082, TEST-083, TEST-087 |
| HU-008 | TEST-040 a TEST-043, TEST-077 |
| HU-009 | TEST-044, TEST-045, TEST-079 |
| HU-010 | TEST-046 a TEST-049 |
| HU-011 | TEST-021 a TEST-024 |
| RN-001 | TEST-033, TEST-043 |
| RN-002 | TEST-026, TEST-032, TEST-034, TEST-038 |
| RN-003 | TEST-032, TEST-040 |
| RN-004 | TEST-036, TEST-037 |
| RN-005 | TEST-046 a TEST-048, TEST-050 a TEST-052 |
| RN-006 | TEST-001 a TEST-003, TEST-014 |
| RN-007 | TEST-010 |
| RN-008 | TEST-017 a TEST-019 |
| RN-009 | TEST-053 |
| RN-010 | TEST-011, TEST-013 |
| RN-011 | TEST-004, TEST-005, TEST-015, TEST-039 |
| RN-012 | TEST-012, TEST-016, TEST-021, TEST-022, TEST-038, TEST-053 |
| RN-013 | TEST-082 a TEST-087 |
| RNF-001 | TEST-060, TEST-076, TEST-077 |
| RNF-002 | TEST-059, TEST-078 |
| RNF-003 | TEST-062 a TEST-066 |
| RNF-004 | TEST-057, TEST-074, TEST-075 |
| RNF-005 | TEST-054, TEST-079 a TEST-081 |
| RNF-006 | TEST-055, TEST-056, TEST-058, TEST-061, TEST-079 |
| RNF-007 | TEST-067 a TEST-073 |
| PER-001 | Revisión manual (sec. 7) |

## Historial de versiones
| Versión | Fecha | Cambio |
|---|---|---|
| 1.0 | 29/11/2026 | Plan inicial (81 pruebas) |
| 1.1 | 30/11/2026 | Revisión del equipo (A1 a A4): TEST-066 y TEST-078 usan `App.ejecutar` y carpeta temporal; TEST-073 provoca el fallo con una carpeta `.tmp`; TEST-045 y TEST-049 respetan DEC-016; `mvnw.cmd` y `tasks/` v1.1 (IA-012) |
| 1.2 | 30/11/2026 | Actividad 9: TEST-082 a TEST-087 para el límite de préstamos activos. Se conservan los 81 IDs de regresión |
