# TASK-002 · Modelo de datos

> Actividad 5 · Prompt 3.2 (ver `review/act-5-tareas.md`). Entrada: `docs/technical-spec.md` v1.0 y `docs/requirements.md` v1.3.

| Campo | Detalle |
|---|---|
| Objetivo | Crear las entidades y enumeraciones del modelo con sus restricciones de construcción. |
| Requisitos | RN-005, RN-007, RN-009, RN-012 · DEC-016 |
| Casos de uso | Todos |
| Depende de | TASK-001 |
| Resultado esperado | Clases del modelo según `technical-spec.md` sec. 4: `id` y `codigo` son `final` y sin *setter*; `Prestamo.estaActivo()` y `Prestamo.estaVencido(hoy)`; `DatosBiblioteca` con las listas `libros`, `ejemplares` y `prestamos`. |
| Pruebas | TEST-010, TEST-050 a TEST-053 (`tests/test-plan.md`, sec. 8) |
| Estado | Implementada y verificada localmente. Revisión del equipo pendiente. |

## Archivos que puede crear o modificar

- `src/co/edu/unal/biblioteca/modelo/`: `Libro.java`, `Ejemplar.java`, `Prestamo.java`, `EstadoEjemplar.java`, `Modalidad.java`, `DatosBiblioteca.java`

Cualquier otro archivo queda fuera de esta tarea (AGENT.md, regla 3).

## Criterios de aceptación

- [ ] `EstadoEjemplar` tiene exactamente `DISPONIBLE`, `PRESTADO`, `DADO_DE_BAJA` (RN-009)
- [ ] `Modalidad` tiene exactamente `PRESTABLE`, `SOLO_CONSULTA` (RN-012)
- [ ] `estaActivo()` es verdadero solo si `fechaDevolucion` es `null`
- [ ] `estaVencido(hoy)` es verdadero solo si está activo y `fechaPrevista` es anterior a `hoy`; con `fechaPrevista` = `hoy` es falso (RN-005, HU-010-CA2)
- [ ] No hay *setter* para `Libro.id` ni para `Ejemplar.codigo` (RN-007)

## Fuera de esta tarea

Validaciones de reglas de negocio (van en los servicios); lectura o escritura de archivos; métodos que nadie usa todavía

## Resultado de implementación

`mvnw.cmd -B -ntp clean test` terminó con código 0. Casos ejecutados: TEST-010, TEST-050, TEST-051, TEST-052, TEST-053. Regresión acumulada: 6 ejecuciones, 0 fallos, 0 errores, 0 omitidas. [Registro de Maven](../review/actividad-7/TASK-002.txt).
