# Registro de decisiones

| ID | Fecha | Decisión | Alternativas | Justificación | Estado |
|---|---|---|---|---|---|
| DEC-000 | 2026-11-26 | Lenguaje: **Java** | Python | Preferencia del equipo (permitido por el taller) | Aprobada |
| DEC-001 | 2026-11-28 | **Maven** + **JUnit 5**; código en `src/` y pruebas automatizadas en `tests/java/` (configurado en `pom.xml`) | Maven estándar (`src/test/java`); `javac` + JUnit sin herramienta | Respeta la estructura exigida por el taller sin perder la automatización de Maven | Aprobada |
| DEC-002 | 2026-11-26 | Un libro puede tener **varios ejemplares**; se presta el ejemplar | 1 libro = 1 ejemplar | El enunciado distingue "libro" y "ejemplar" (P1) | Aprobada |
| DEC-003 | 2026-11-26 | Sin registro de estudiantes: el préstamo guarda **código y nombre** | Registro de estudiantes | Mínimo necesario (P2) | Aprobada |
| DEC-004 | 2026-11-26 | Datos **persistentes en archivo local** | Solo en memoria | Reemplazar hojas de cálculo (P3) | Aprobada |
| DEC-005 | 2026-11-26 | Fecha prevista de devolución **ingresada por el bibliotecario** | Plazo fijo automático | Flexibilidad (P4) | Aprobada |
| DEC-006 | 2026-11-28 | Se edita **título y autor** del libro; se **da de baja** un ejemplar solo si está disponible | Solo registrar; editar y eliminar ambos | Corregir errores sin perder historial de préstamos (Q1) | Aprobada |
| DEC-007 | 2026-11-28 | Los identificadores de libro y ejemplar los **ingresa el bibliotecario** | Generados por el sistema | Usar los códigos que ya tiene la biblioteca (Q2) | Aprobada |
| DEC-008 | 2026-11-28 | Fecha de préstamo y de devolución = **fecha del día** (automática) | Ingresada por el bibliotecario | Evita errores de digitación (Q3) | Aprobada |
| DEC-009 | 2026-11-28 | Consulta del catálogo: **listar todo + buscar** por título o autor | Solo listar | Encontrar disponibilidad rápido (CE-1) (Q4) | Aprobada |
| DEC-010 | 2026-11-28 | Modalidad **por ejemplar**: *Prestable* o *Solo consulta*; se puede cambiar si el ejemplar está disponible | Por libro; modalidad fija | Un mismo libro puede tener copias de sala y copias prestables (bibliotecas universitarias) | Aprobada |
| DEC-011 | 2026-11-28 | Si falla el guardado, la operación **se cancela** y se informa | Aplicar en memoria y avisar | Evita que el bibliotecario crea que algo quedó guardado (RNF-007) | Aprobada |
| DEC-012 | 2026-11-28 | Catálogo ordenado por **título** (ejemplares por código); préstamos por **fecha prevista**, de la más antigua a la más reciente | Orden de registro; por identificador | Facilita encontrar libros y ver primero los préstamos más atrasados | Aprobada |
| DEC-013 | 2026-11-28 | Persistencia en **un archivo JSON** con **Gson**. Únicas dependencias: Gson y JUnit 5 | CSV sin dependencias; serialización Java | Legible y sin problemas con comas o tildes en los títulos | Aprobada |
| DEC-014 | 2026-11-28 | **Java 17** | Java 21 | LTS más extendida en los equipos | Aprobada |
| DEC-015 | 2026-11-28 | Arquitectura en **4 capas**: consola, servicio, persistencia, modelo | Todo en una clase | Permite probar las reglas sin la consola | Aprobada |
| DEC-016 | 2026-11-28 | El estado `PRESTADO` se **guarda** en el ejemplar y se verifica contra los préstamos activos al cargar | Calcularlo desde los préstamos | Listado y validaciones más simples | Aprobada |
| DEC-017 | 2026-11-28 | Ante un fallo de guardado, el servicio **deshace** el cambio de esa operación; el archivo se escribe en un `.tmp` y se reemplaza de forma atómica | Copiar todos los datos antes de operar | Menos código; el archivo nunca queda a medio escribir | Aprobada |
| DEC-018 | 2026-11-30 | Aplicar RN-013 al registrar préstamos nuevos. Los datos históricos se cargan sin migración y pueden devolverse. Las operaciones de préstamo se rechazan mientras el estudiante tenga tres o más activos | Rechazar o modificar archivos históricos que ya excedan el límite | Permite recuperar el cumplimiento por devoluciones, sin perder datos | Propuesta de la Actividad 9, pendiente de revisión |
