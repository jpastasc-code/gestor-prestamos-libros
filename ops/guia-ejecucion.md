# Guía de ejecución local

## Requisitos

- Un JDK 17 con `java` y `javac` en el `PATH`. Comprueba ambos con `java -version` y `javac -version`.
- Conexión a Internet en la primera compilación para que Maven Wrapper descargue Maven y sus dependencias. El repositorio incluye el Wrapper.
- Permiso para crear y actualizar la carpeta `datos/` en el directorio desde el que se inicia el programa. Usa una sola instancia por archivo.

Trabaja desde la raíz de una copia del repositorio que contenga la versión que vas a ejecutar. El límite de tres préstamos está en la rama `act-9-evolucion` hasta que se incorpore a `main`. Si Maven muestra otro Java, usa `mvnw.cmd -version` para confirmar el JDK que eligió y corrige `JAVA_HOME` para que apunte a tu instalación de JDK 17.

## Compilar y ejecutar las pruebas

En Windows PowerShell:

```powershell
.\mvnw.cmd -version
.\mvnw.cmd clean verify
java -jar .\target\gestor-prestamos-libros-1.0.0.jar
```

`clean verify` ejecuta las pruebas y construye el JAR ejecutable con Gson. Si ya tienes el JAR compilado, basta ejecutar el último comando. Maven guarda el detalle de JUnit en `target/surefire-reports/`. La Actividad 9 comprobó en Windows **96 ejecuciones**, sin fallos, errores ni omisiones. En Linux o macOS, los comandos equivalentes usan `./mvnw clean verify` y `java -jar target/gestor-prestamos-libros-1.0.0.jar`. [Evidencia de la regresión](../review/actividad-9/maven.txt)

## Recorrido rápido

1. Elige **1** y registra un libro ficticio con identificador, título y autor.
2. Elige **3**, introduce el identificador del libro y registra un ejemplar con modalidad **1. Prestable**.
3. Elige **6** y presta ese ejemplar a un estudiante ficticio. Escribe una fecha igual o posterior a hoy y usa cuatro cifras para el año, en formato DD/MM/AAAA.
4. Elige **8 → 1** para ver el préstamo activo. Sal con **0**, vuelve a iniciar el JAR desde el mismo directorio y consulta de nuevo.
5. Elige **7** para devolver el ejemplar. Comprueba en **5 → 1** que esté disponible y en **8 → 1** que el préstamo haya desaparecido del listado de activos.

El tercer préstamo activo de un estudiante se permite. Al intentar un cuarto, la consola informa el límite y conserva el ejemplar disponible. Cuando el total baja de tres tras una devolución, puedes registrar otro.

## Datos y resolución de problemas

- El archivo es `datos/biblioteca.json`, relativo al directorio de arranque. Se crea con la primera operación que guarda datos. Para una demostración aislada, abre la consola en otra carpeta con permisos de escritura e invoca el JAR con su ruta absoluta.
- Si aparece un error de guardado, comprueba el permiso de escritura y que se esté usando una sola instancia. Si quedó un temporal `biblioteca.json.tmp`, cierra la aplicación, conserva una copia del JSON y aparta el temporal antes de reintentar.
- Si el archivo está dañado, el programa informa el problema, termina con código 1 y conserva el archivo. Antes de corregirlo o restaurar una copia válida, guarda el archivo original para su revisión.
