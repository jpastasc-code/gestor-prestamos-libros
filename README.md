# Gestor de préstamos de libros

Taller **Desarrollo de software dirigido por especificaciones con asistencia de IA** · Ingeniería de Software · UNAL.

Aplicación de consola en **Java** para administrar el catálogo de una biblioteca universitaria y registrar préstamos y devoluciones, desarrollada con el ciclo *Spec-Driven Development* (Iroko, 2026).

## Equipo
- Juan Andrés Pastas
- Juan Andrés Sánchez
- Juan Andrés García

## Estructura
| Carpeta | Contenido |
|---|---|
| `docs/` | Intención, requisitos, especificaciones, trazabilidad, decisiones, convenciones |
| `tasks/` | Tareas de implementación (TASK) |
| `tests/` | Planes y casos de prueba (TEST) |
| `src/` | Código fuente |
| `review/` | Revisiones, registro de cambios e interacciones con la IA |
| `agent/` | `AGENT.md`, contexto y prompts usados con la IA |
| `ops/` | Guía de ejecución y mantenimiento |

## Avance
| Act. | Fase | Estado |
|---|---|---|
| 0 | Espacio de trabajo | Completada |
| 1 | Intención | Completada |
| 2 | Requisitos | Completada |
| 3 | Producto | Completada |
| 4 | Diseño técnico | Completada |
| 5 | Tareas | Completada |
| 6 | Pruebas | Completada |
| 7 | Implementación | Verificada localmente, pendiente de revisión del equipo |
| 8 | Revisión | Informe y guía preparados. Validación del equipo pendiente |
| 9 | Evolución | Límite de tres préstamos verificado localmente. Revisión del equipo pendiente |

## Ejecución
Con JDK 17, ejecuta `mvnw.cmd clean test` y `mvnw.cmd package` en Windows (`./mvnw` en sistemas POSIX). Inicia la consola con `java -jar target/gestor-prestamos-libros-1.0.0.jar`.

[Guía de ejecución](ops/guia-ejecucion.md) · [Informe de la Actividad 8](review/act-8-revision.md) · [Resultados de la Actividad 7](review/act-7-implementacion.md) · [Evolución y resultados de la Actividad 9](ops/maintenance-notes.md).

## Referencia
Iroko, G. (2026). *Spec-Driven AI Engineering*. Primera edición.
