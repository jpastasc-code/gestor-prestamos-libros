# Actividad 8 · Revisión y preparación para la entrega

**Fecha:** 30/11/2026. **Resultado técnico:** ejecución local demostrada. **Cierre:** pendiente de revisión del equipo y de decidir el tratamiento de H2.

## Método

El enunciado del taller (p. 4) remite al Prompt 3.4, *Stage gate review*, y a las secciones 3.8 y 3.10 de Iroko (2026). Se aplicó la [adaptación del prompt basada en el enunciado](../agent/prompt-library.md#actividad-8--stage-gate-review). Se contrastaron la intención, los [requisitos v1.3](../docs/requirements.md), la [especificación de producto](../docs/product-spec.md), el [diseño técnico](../docs/technical-spec.md), el [plan de tareas](../tasks/task-index.md), el [plan de pruebas](../tests/test-plan.md) y el código con la evidencia ejecutada. La revisión asistida deja la aprobación formal al equipo.

La revisión ejecutó el árbol de código del commit `9bc95b6` en la rama de revisión. Git confirmó que su contenido coincidía con `2b0c42f`, el resultado del [PR #19](https://github.com/jpastasc-code/gestor-prestamos-libros/pull/19), y con `10282cb`, el commit de TASK-012.

## Resultado de la revisión

| Aspecto | Comprobación y resultado |
|---|---|
| HU-001 a HU-011 y RN-001 a RN-012 | Se ejecutaron los casos del plan y se recorrieron las opciones 0–8 en el JAR con datos ficticios. Se observaron altas, edición, baja, cambio de modalidad, búsqueda, préstamo, devolución y consultas. El préstamo duplicado se rechazó y los préstamos activos y vencidos se consultaron por separado. |
| RNF-001 a RNF-004 y RNF-007 | El JSON UTF-8 se volvió a cargar en procesos nuevos. El catálogo arrancó vacío sin archivo. Un archivo dañado produjo código 1 y se conservó byte a byte. Un bloqueo de la escritura temporal canceló el alta, conservó el JSON y mantuvo el menú disponible. |
| PER-001 y RNF-005 | La inspección de `App` y la lectura de las salidas de cada opción mostraron acceso directo al menú y mensajes en español que distinguen confirmación, error y resultado vacío. Los códigos de estudiante solo se pidieron durante el préstamo. |
| RNF-006 | La ruta habitual de entrada y salida DD/MM/AAAA pasó. El JAR rechazó un formato ISO ingresado en consola y mostró la fecha esperada. H2 documenta un límite del formato. |
| Diseño y alcance | La consola invoca los servicios, el repositorio usa Gson con archivo temporal y reemplazo atómico, y el modelo conserva las tres listas y la invariante de DEC-016. El POM declara Java 17, Gson y JUnit 5 como dependencias directas. Se inspeccionaron el diff consolidado de la Actividad 7 y las opciones del menú frente a RES-001 a RES-006. La versión sigue siendo local, monousuario y de consola. |

**Regresión:** Temurin 17.0.21.1 y Maven 3.9.9. `mvnw.cmd -B -ntp clean verify` terminó con `BUILD SUCCESS`: **81 IDs, 90 invocaciones, 0 fallos, 0 errores y 0 omitidas**. Se verificaron los XML de Surefire, las nueve invocaciones de TEST-004 y la prueba inicial ProyectoTest. El JAR contiene la clase principal y Gson. [Registro de Maven](actividad-8/maven.txt)

**Ejecución local:** se invocó el JAR en procesos reales con entradas controladas y directorios temporales. La transcripción incluye las nueve ejecuciones y sus códigos de salida. Se revisó la legibilidad de los mensajes del menú a partir de esas salidas. [Transcripción de consola](actividad-8/consola.txt)

## Hallazgos y riesgos

| ID | Hallazgo | Estado |
|---|---|---|
| H1 | GitHub marcó los 12 PR anteriores como fusionados, pero en `main` (`546c6b8`) solo estaba incorporada TASK-001. Los demás PR apuntaban a ramas de tareas. | Se integró el árbol completo en la rama de revisión. Su llegada a `main` depende de la revisión y fusión del PR de esta actividad. |
| H2 | En RNF-006, `DateTimeFormatter` con `dd/MM/uuuu` y resolución estricta acepta un año ampliado con signo. El JAR aceptó `01/01/+10000`, lo mostró en pantalla y guardó `+10000-01-01`. TEST-056 no cubre ese borde. | Pendiente. El equipo puede corregir el ancho del año y añadir una regresión específica antes de cerrar el requisito. |
| H3 | Maven Shade informó solapamientos al empaquetar el JAR. El empaquetado terminó y el JAR ejecutó la consola y el almacenamiento JSON. | Observación de empaquetado. El alcance de la verificación fue Windows 11. |
| H4 | Un cierre abrupto puede dejar un `biblioteca.json.tmp` que impida el guardado siguiente. La simulación con un temporal ocupado confirmó el rechazo y la conservación del archivo anterior. | La guía documenta una recuperación manual con la aplicación cerrada y una copia de los datos. |

Los resultados de Maven se contrastaron con Surefire y las afirmaciones de fusión con Git y las bases reales de los PR. Los cambios de esta actividad registran la integración y la revisión. La [guía de ejecución](../ops/guia-ejecucion.md) cubre el uso local y la [matriz de trazabilidad](../docs/traceability.md) registra lo observado y el estado de H2.
