# TASK-001 · Proyecto Maven y punto de entrada

> Actividad 5 · Prompt 3.2 (ver `review/act-5-tareas.md`). Entrada: `docs/technical-spec.md` v1.0 y `docs/requirements.md` v1.3.

| Campo | Detalle |
|---|---|
| Objetivo | Dejar un proyecto Java 17 que compila y ejecuta pruebas con Maven, con el código en `src/` y las pruebas en `tests/java/`. |
| Requisitos | RES-001, RES-002 · DEC-001, DEC-013, DEC-014 |
| Casos de uso | — |
| Depende de | Ninguna |
| Resultado esperado | `mvn test` compila y ejecuta las pruebas; `mvn package` genera un JAR ejecutable con `App` como clase principal. |
| Pruebas | Ninguna propia: se comprueba al compilar y ejecutar `mvn test` (criterios de aceptación de esta tarea) |
| Estado | Pendiente |

## Archivos que puede crear o modificar

- `pom.xml`
- `src/co/edu/unal/biblioteca/App.java` (solo un `main` que imprime el nombre de la aplicación)
- `tests/java/co/edu/unal/biblioteca/ProyectoTest.java` (una prueba trivial que confirma que JUnit corre)
- `.gitignore` (agregar `target/` y `datos/`)

Cualquier otro archivo queda fuera de esta tarea (AGENT.md, regla 3).

## Criterios de aceptación

- [ ] `pom.xml` declara Java 17 (`maven.compiler.release` = 17), `sourceDirectory` = `src`, `testSourceDirectory` = `tests/java`
- [ ] Las únicas dependencias son Gson y JUnit 5 (Jupiter), con versión fija (DEC-013)
- [ ] `mvn test` termina en `BUILD SUCCESS`
- [ ] `java -jar target/<jar>` imprime el nombre de la aplicación y termina

## Fuera de esta tarea

Clases del modelo, servicios o consola; otras dependencias o plugins que no sean los de compilar, probar y empaquetar
