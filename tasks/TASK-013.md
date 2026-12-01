# TASK-013 · Limitar préstamos activos por estudiante

- **Requisitos:** HU-007-CA10, RN-013 y DEC-018. **Caso de uso:** CU-006.
- **Depende de:** TASK-008, TASK-009 y TASK-012.
- **Resultado esperado:** el tercer préstamo se registra. Uno nuevo se rechaza con tres o más activos, con mensaje en español y sin modificar datos.
- **Criterios:** el conteo agrupa por código, incluye vencidos y excluye devueltos. Una devolución guardada deja disponible un cupo cuando el total baja de tres. Un archivo anterior conserva su historial y se carga aunque contenga más de tres activos por estudiante.
- **Pruebas:** TEST-082 a TEST-087 y suite de regresión completa.
- **Código y pruebas autorizados:** `PrestamoServicio.java`, `LimitePrestamosTest.java` y una prueba adicional en `ConsolaTest.java`. Se conservan el esquema JSON, el menú y la forma de registrar estudiantes.
- **Estado:** implementada y verificada localmente. Revisión del equipo pendiente.

Maven ejecutó TEST-082 a TEST-087 y la regresión completa. Resultado final: 96 invocaciones, sin fallos, errores ni omisiones. [Evidencia Maven](../review/actividad-9/maven.txt) · [Recorrido del JAR](../review/actividad-9/consola.txt)
