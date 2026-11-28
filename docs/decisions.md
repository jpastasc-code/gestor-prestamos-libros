# Registro de decisiones

| ID | Fecha | Decisión | Alternativas | Justificación | Estado |
|---|---|---|---|---|---|
| DEC-000 | 2026-11-26 | Lenguaje: **Java** | Python | Preferencia del equipo (permitido por el taller) | Aprobada |
| DEC-001 | 2026-11-26 | Ubicación de pruebas automatizadas y herramienta de construcción (Maven, Gradle o javac + JUnit) | `src/test/java` (Maven) o `tests/` (taller) | Se decide en el diseño técnico | Pendiente (Act. 4) |
| DEC-002 | 2026-11-26 | Un libro puede tener **varios ejemplares**; se presta el ejemplar | 1 libro = 1 ejemplar | El enunciado distingue "libro" y "ejemplar" (P1) | Aprobada |
| DEC-003 | 2026-11-26 | Sin registro de estudiantes: el préstamo guarda **código y nombre** | Registro de estudiantes | Mínimo necesario (P2) | Aprobada |
| DEC-004 | 2026-11-26 | Datos **persistentes en archivo local** | Solo en memoria | Reemplazar hojas de cálculo (P3) | Aprobada |
| DEC-005 | 2026-11-26 | Fecha prevista de devolución **ingresada por el bibliotecario** | Plazo fijo automático | Flexibilidad (P4) | Aprobada |
| DEC-006 | 2026-11-28 | Se edita **título y autor** del libro; se **da de baja** un ejemplar solo si está disponible | Solo registrar; editar y eliminar ambos | Corregir errores sin perder historial de préstamos (Q1) | Aprobada |
| DEC-007 | 2026-11-28 | Los identificadores de libro y ejemplar los **ingresa el bibliotecario** | Generados por el sistema | Usar los códigos que ya tiene la biblioteca (Q2) | Aprobada |
| DEC-008 | 2026-11-28 | Fecha de préstamo y de devolución = **fecha del día** (automática) | Ingresada por el bibliotecario | Evita errores de digitación (Q3) | Aprobada |
| DEC-009 | 2026-11-28 | Consulta del catálogo: **listar todo + buscar** por título o autor | Solo listar | Encontrar disponibilidad rápido (CE-1) (Q4) | Aprobada |
| DEC-010 | 2026-11-28 | Modalidad **por ejemplar**: *Prestable* o *Solo consulta*; se puede cambiar si el ejemplar está disponible | Por libro; modalidad fija | Un mismo libro puede tener copias de sala y copias prestables (bibliotecas universitarias) | Aprobada |
