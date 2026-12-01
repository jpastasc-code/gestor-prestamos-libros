# TASK-001 · Proyecto Maven y punto de entrada

> Actividad 5 · Prompt 3.2 (ver `review/act-5-tareas.md`). Entrada: `docs/technical-spec.md` v1.0 y `docs/requirements.md` v1.3.

| Campo | Detalle |
|---|---|
| Objetivo | Dejar un proyecto Java 17 que compila y ejecuta pruebas con Maven, con el código en `src/` y las pruebas en `tests/java/`, y que cualquier integrante puede construir sin instalar Maven (Maven Wrapper). |
| Requisitos | RES-001, RES-002 · DEC-001, DEC-013, DEC-014 |
| Casos de uso | — |
| Depende de | Ninguna |
| Resultado esperado | `mvnw.cmd test` compila y ejecuta las pruebas; `mvnw.cmd package` genera un JAR ejecutable que **incluye sus dependencias** (Gson), con `App` como clase principal. |
| Pruebas | Ninguna propia: se comprueba al compilar y ejecutar `mvnw.cmd test` (criterios de aceptación de esta tarea) |
| Estado | Implementada y verificada localmente. Revisión del equipo pendiente. |

## Archivos que puede crear o modificar

- `pom.xml`
- `src/co/edu/unal/biblioteca/App.java` (solo un `main` que imprime el nombre de la aplicación)
- `tests/java/co/edu/unal/biblioteca/ProyectoTest.java` (una prueba trivial que confirma que JUnit corre)
- `mvnw`, `mvnw.cmd` y `.mvn/wrapper/maven-wrapper.properties` (generados con `mvn wrapper:wrapper`)

Cualquier otro archivo queda fuera de esta tarea (AGENT.md, regla 3).

## Criterios de aceptación

- [ ] `pom.xml` declara Java 17 (`maven.compiler.release` = 17), `sourceDirectory` = `src`, `testSourceDirectory` = `tests/java`
- [ ] Las únicas dependencias son Gson y JUnit 5 (Jupiter), con versión fija (DEC-013)
- [ ] `mvnw.cmd test` termina en `BUILD SUCCESS` en un equipo que solo tiene JDK 17 (sin Maven instalado)
- [ ] El empaquetado incluye las dependencias en el JAR (por ejemplo, `maven-shade-plugin`), para que `java -jar` siga funcionando cuando se use Gson (TASK-004 en adelante)
- [ ] `java -jar target/<jar>` imprime el nombre de la aplicación y termina

## Fuera de esta tarea

Clases del modelo, servicios o consola; `.gitignore` (ya ignora `target/` y `datos/`); otras dependencias o plugins que no sean los de compilar, probar, empaquetar con dependencias y el wrapper

## Resultado de implementación

`mvnw.cmd -B -ntp clean test` terminó con código 0. Casos ejecutados: ProyectoTest (arranque de JUnit). Regresión acumulada: 1 ejecuciones, 0 fallos, 0 errores, 0 omitidas. [Registro de Maven](../review/actividad-7/TASK-001.txt).

El JAR incluye Gson y el punto de entrada. Salida 0. Imprimió «Gestor de préstamos de libros».
