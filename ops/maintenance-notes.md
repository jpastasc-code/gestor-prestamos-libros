# Notas de mantenimiento · Actividad 9

## Cambio solicitado

El enunciado del taller, página 4, fija un máximo de tres préstamos activos simultáneos para cada estudiante. La evolución parte de `d0c64fc`, con el PR #20 de la Actividad 8 incorporado.

| Artefacto | Cambio |
|---|---|
| Intención y requisitos | CAP-4, HU-007-CA10 y RN-013 establecen el límite por estudiante. |
| Producto y diseño | CU-006 informa el rechazo y vuelve al menú. `PrestamoServicio` cuenta por código los préstamos sin devolución antes de modificar el estado o guardar. |
| Tareas y pruebas | TASK-013 vincula los seis casos nuevos y el plan conserva los 81 IDs anteriores. |
| Datos | DEC-018 mantiene el esquema JSON y permite cargar y devolver préstamos históricos. Si un estudiante ya excedía el límite, puede devolver ejemplares y vuelve a poder pedir un préstamo cuando su total baja de tres. |

La comparación usa el código sin espacios en los extremos y distingue mayúsculas. Un préstamo vencido sigue contando hasta su devolución. El nombre del estudiante se usa para mostrar el registro.

La [especificación](../docs/requirements.md), el [diseño](../docs/technical-spec.md) y el [plan](../tests/test-plan.md) se registraron en un commit anterior a la implementación. La [trazabilidad](../docs/traceability.md) enlaza requisitos, tarea, componentes y pruebas.

## Verificación ejecutada

| Ejecución | Resultado observado |
|---|---|
| TEST-082 a TEST-087 antes del cambio | Cuatro fallos esperados. La versión base concedía préstamos por encima del límite y la consola carecía del mensaje de rechazo. |
| Mismos casos tras incorporar RN-013 | Seis aprobados. |
| `mvnw.cmd -B -ntp clean verify` con JDK 17 | 87 IDs, 96 invocaciones, cero fallos, errores u omisiones. Incluye nueve invocaciones de TEST-004 y ProyectoTest. JAR empaquetado. |
| Tres arranques del JAR en directorio temporal | Aceptó tres préstamos, rechazó un cuarto con el JSON intacto y permitió otro tras registrar una devolución. |

[Salida Maven](../review/actividad-9/maven.txt) · [Transcripción de consola](../review/actividad-9/consola.txt)

La aprobación formal corresponde al equipo. El formato de año ampliado identificado en H2 de la [Actividad 8](../review/act-8-revision.md) sigue documentado por separado.
