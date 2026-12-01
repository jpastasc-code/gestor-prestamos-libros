# Especificación del producto

> Actividad 3 (Iroko, 2026, cap. 3, sec. 3.3). Entrada: `docs/requirements.md` v1.3. Proceso y revisión: `review/act-3-producto.md`.
> **Versión:** 1.1 · **Estado:** CU-006 actualizado para la Actividad 9, pendiente de revisión del equipo. La versión 1.0 fue aprobada.

## 1. Rol y objetivo del usuario
| Rol | Objetivo general |
|---|---|
| Bibliotecario (único actor) | Mantener el catálogo y controlar préstamos y devoluciones sin hojas de cálculo |

## 2. Recorrido general en consola
1. El bibliotecario inicia la aplicación (CU-009).
2. El sistema muestra el **menú principal** con opciones numeradas (RNF-005).
3. El bibliotecario elige una opción, completa los datos que se le piden y recibe un mensaje de confirmación o de error.
4. El sistema vuelve al menú principal hasta que el bibliotecario elige **Salir**.

**Menú principal (propuesta)**
| Opción | Función | CU |
|---|---|---|
| 1 | Registrar libro | CU-001 |
| 2 | Editar libro | CU-002 |
| 3 | Registrar ejemplar | CU-003 |
| 4 | Dar de baja / cambiar modalidad de ejemplar | CU-004 |
| 5 | Consultar catálogo (listar o buscar) | CU-005 |
| 6 | Registrar préstamo | CU-006 |
| 7 | Registrar devolución | CU-007 |
| 8 | Consultar préstamos (activos o vencidos) | CU-008 |
| 0 | Salir | — |

## 3. Casos de uso

**Comportamiento común a todos los CU**
- **Entrada inválida en el menú:** si el bibliotecario ingresa una opción inexistente o texto no numérico, el sistema muestra un error y vuelve a mostrar el menú (RNF-004).
- **Guardado:** toda operación que modifica datos se guarda en el archivo antes de mostrar la confirmación (RNF-001). Si el guardado falla, la operación se cancela, los datos quedan como estaban y se muestra un error (RNF-007).
- Tras cualquier rechazo, los datos quedan **sin cambios** y el sistema vuelve al menú principal.

---

### CU-001 · Registrar libro
| Campo | Detalle |
|---|---|
| Actor / objetivo | Bibliotecario / agregar un libro al catálogo |
| HU relacionadas | HU-001 |
| Reglas | RN-006, RN-011 |
| Precondiciones | Ninguna |
| Postcondiciones | El libro existe en el catálogo, sin ejemplares |

**Flujo principal**
1. El bibliotecario elige "Registrar libro".
2. El sistema pide identificador, título y autor.
3. El bibliotecario ingresa los datos.
4. El sistema valida los datos, registra el libro y muestra confirmación.

**Flujos alternativos y excepciones**
| ID | Paso | Condición | Resultado |
|---|---|---|---|
| E1 | 4 | El identificador ya existe | Rechaza: "identificador ya registrado" |
| E2 | 4 | Algún campo vacío o solo con espacios | Rechaza indicando el campo faltante |

---

### CU-002 · Editar libro
| Campo | Detalle |
|---|---|
| Actor / objetivo | Bibliotecario / corregir el título o el autor de un libro |
| HU relacionadas | HU-002 |
| Reglas | RN-007, RN-011 |
| Precondiciones | El libro está registrado |
| Postcondiciones | El libro tiene el nuevo título y/o autor; su identificador no cambia |

**Flujo principal**
1. El bibliotecario elige "Editar libro" e ingresa el identificador.
2. El sistema muestra el título y el autor actuales, y pregunta qué campo modificar: título, autor o ambos.
3. El bibliotecario elige y escribe el nuevo valor (o valores).
4. El sistema valida, actualiza el libro y muestra confirmación.

**Flujos alternativos y excepciones**
| ID | Paso | Condición | Resultado |
|---|---|---|---|
| E1 | 2 | El identificador no existe | "Libro no encontrado" |
| E2 | 4 | Un nuevo valor está vacío | Rechaza; el libro conserva sus datos anteriores |

---

### CU-003 · Registrar ejemplar
| Campo | Detalle |
|---|---|
| Actor / objetivo | Bibliotecario / agregar una copia física a un libro |
| HU relacionadas | HU-003 |
| Reglas | RN-006, RN-009, RN-010, RN-011, RN-012 |
| Precondiciones | El libro está registrado |
| Postcondiciones | El ejemplar queda asociado al libro, en estado *Disponible* y con la modalidad elegida |

**Flujo principal**
1. El bibliotecario elige "Registrar ejemplar" e ingresa el identificador del libro.
2. El sistema muestra el título del libro y pide el código del ejemplar y la modalidad (1 *Prestable*, 2 *Solo consulta*).
3. El bibliotecario ingresa los datos.
4. El sistema valida, registra el ejemplar y muestra confirmación.

**Flujos alternativos y excepciones**
| ID | Paso | Condición | Resultado |
|---|---|---|---|
| E1 | 2 | El libro no existe | "Libro no encontrado" |
| E2 | 4 | El código ya existe en cualquier libro | Rechaza: "código ya registrado" |
| E3 | 4 | Código vacío | Rechaza |
| E4 | 4 | Modalidad distinta de 1 o 2 | Rechaza: "modalidad no válida" |

---

### CU-004 · Actualizar ejemplar (dar de baja o cambiar modalidad)
| Campo | Detalle |
|---|---|
| Actor / objetivo | Bibliotecario / retirar un ejemplar del servicio o cambiar si se presta |
| HU relacionadas | HU-004, HU-011 |
| Reglas | RN-008, RN-009, RN-012 |
| Precondiciones | El ejemplar está registrado y en estado *Disponible* |
| Postcondiciones | **Baja:** estado *Dado de baja*, conserva su historial. **Modalidad:** queda con la nueva modalidad |

**Flujo principal**
1. El bibliotecario elige "Dar de baja / cambiar modalidad" e ingresa el código del ejemplar.
2. El sistema muestra el libro, el estado y la modalidad actuales, y ofrece: 1 Dar de baja, 2 Cambiar modalidad.
3. El bibliotecario elige una acción.
4. El sistema aplica la acción y muestra confirmación. Si cambia la modalidad, pasa a la otra (*Prestable* a *Solo consulta* o al revés).

**Flujos alternativos y excepciones**
| ID | Paso | Condición | Resultado |
|---|---|---|---|
| E1 | 2 | El código no existe | "Ejemplar no encontrado" |
| E2 | 2 | El ejemplar está *Prestado* | Rechaza: "tiene un préstamo activo" (no se muestran las acciones) |
| E3 | 2 | El ejemplar está *Dado de baja* | Rechaza: "el ejemplar está dado de baja" |
| E4 | 3 | Acción distinta de 1 o 2 | Rechaza: "opción no válida" |

---

### CU-005 · Consultar catálogo
| Campo | Detalle |
|---|---|
| Actor / objetivo | Bibliotecario / saber qué ejemplares hay y cuáles se pueden prestar |
| HU relacionadas | HU-005, HU-006 |
| Reglas | RN-009, RN-012 |
| Precondiciones | Ninguna |
| Postcondiciones | Ninguna (no modifica datos) |

**Flujo principal (listar todo)**
1. El bibliotecario elige "Consultar catálogo" y la opción "Listar todo".
2. El sistema muestra cada libro, ordenado por título: identificador, título, autor y cantidad de ejemplares disponibles para préstamo; y bajo cada libro, sus ejemplares ordenados por código, con su estado y modalidad.

**Flujos alternativos y excepciones**
| ID | Paso | Condición | Resultado |
|---|---|---|---|
| A1 | 1 | Elige "Buscar" | El sistema pide un texto y muestra, con el mismo formato, los libros cuyo título o autor lo contienen, sin distinguir mayúsculas |
| E1 | 2 | No hay libros registrados | "El catálogo está vacío" |
| E2 | A1 | Texto de búsqueda vacío | Rechaza la búsqueda |
| E3 | A1 | Sin coincidencias | "Sin resultados" |

---

### CU-006 · Registrar préstamo
| Campo | Detalle |
|---|---|
| Actor / objetivo | Bibliotecario / entregar un ejemplar a un estudiante con fecha de devolución |
| HU relacionadas | HU-007 |
| Reglas | RN-001, RN-002, RN-003, RN-004, RN-011, RN-012, RN-013 |
| Precondiciones | El ejemplar está registrado, *Disponible* y *Prestable* |
| Postcondiciones | Existe un préstamo activo con fecha de préstamo = hoy; el ejemplar queda *Prestado* |

**Flujo principal**
1. El bibliotecario elige "Registrar préstamo" e ingresa el código del ejemplar.
2. El sistema verifica que se pueda prestar y muestra el título del libro.
3. El sistema pide código y nombre del estudiante y la fecha prevista de devolución (DD/MM/AAAA).
4. El bibliotecario ingresa los datos.
5. El sistema valida los datos y comprueba que el estudiante tenga menos de tres préstamos activos. Registra el préstamo con la fecha de hoy, marca el ejemplar como *Prestado* y muestra confirmación.

**Flujos alternativos y excepciones**
| ID | Paso | Condición | Resultado |
|---|---|---|---|
| E1 | 2 | El código no existe | "Ejemplar no encontrado" |
| E2 | 2 | El ejemplar está *Prestado* | Rechaza: "el ejemplar ya está prestado" |
| E3 | 2 | El ejemplar está *Dado de baja* | Rechaza: "el ejemplar está dado de baja" |
| E4 | 2 | El ejemplar es de *Solo consulta* | Rechaza: "ejemplar de consulta en sala" |
| E5 | 5 | Código o nombre del estudiante vacío | Rechaza indicando el campo |
| E6 | 5 | Fecha con formato inválido | Rechaza indicando el formato DD/MM/AAAA |
| E7 | 5 | Fecha prevista anterior a hoy | Rechaza: "la fecha prevista no puede ser anterior a hoy" |
| A1 | 5 | Fecha prevista igual a hoy | Se acepta (préstamo por el día) |
| E8 | 5 | El estudiante tiene tres o más préstamos activos | Informa el límite de tres préstamos activos, conserva los datos y vuelve al menú principal |

---

### CU-007 · Registrar devolución
| Campo | Detalle |
|---|---|
| Actor / objetivo | Bibliotecario / recibir un ejemplar prestado |
| HU relacionadas | HU-008 |
| Reglas | RN-001, RN-003 |
| Precondiciones | El ejemplar tiene un préstamo activo |
| Postcondiciones | El préstamo queda cerrado con fecha de devolución = hoy; el ejemplar vuelve a *Disponible* |

**Flujo principal**
1. El bibliotecario elige "Registrar devolución" e ingresa el código del ejemplar.
2. El sistema muestra el préstamo activo: título, estudiante, fecha de préstamo y fecha prevista.
3. El sistema cierra el préstamo con la fecha de hoy, marca el ejemplar como *Disponible* y muestra confirmación.

**Flujos alternativos y excepciones**
| ID | Paso | Condición | Resultado |
|---|---|---|---|
| E1 | 2 | El código no existe | "Ejemplar no encontrado" |
| E2 | 2 | El ejemplar no tiene préstamo activo | Rechaza: "el ejemplar no tiene un préstamo activo" |

---

### CU-008 · Consultar préstamos
| Campo | Detalle |
|---|---|
| Actor / objetivo | Bibliotecario / saber qué ejemplares están fuera y cuáles están vencidos |
| HU relacionadas | HU-009, HU-010 |
| Reglas | RN-005 |
| Precondiciones | Ninguna |
| Postcondiciones | Ninguna (no modifica datos) |

**Flujo principal (activos)**
1. El bibliotecario elige "Consultar préstamos" y la opción "Activos".
2. El sistema muestra cada préstamo activo, ordenado por fecha prevista (de la más antigua a la más reciente): código del ejemplar, título, código y nombre del estudiante, fecha de préstamo y fecha prevista.

**Flujos alternativos y excepciones**
| ID | Paso | Condición | Resultado |
|---|---|---|---|
| A1 | 1 | Elige "Vencidos" | Muestra, con el mismo formato, solo los préstamos activos con fecha prevista anterior a hoy |
| E1 | 2 | No hay préstamos activos | "No hay préstamos activos" |
| E2 | A1 | No hay préstamos vencidos | "No hay préstamos vencidos" |

---

### CU-009 · Iniciar la aplicación
| Campo | Detalle |
|---|---|
| Actor / objetivo | Bibliotecario / empezar a trabajar con los datos guardados |
| HU relacionadas | Ninguna (requisitos no funcionales) |
| Reglas / RNF | RNF-001, RNF-002, RNF-003, RNF-005, RNF-007 |
| Precondiciones | Ninguna |
| Postcondiciones | Los datos guardados están cargados y se muestra el menú principal |

**Flujo principal**
1. El bibliotecario ejecuta la aplicación.
2. El sistema carga los datos del archivo local.
3. El sistema muestra el menú principal.

**Flujos alternativos y excepciones**
| ID | Paso | Condición | Resultado |
|---|---|---|---|
| A1 | 2 | El archivo no existe | Inicia con catálogo y préstamos vacíos, sin error |
| E1 | 2 | El archivo no se puede leer o está dañado | Informa el problema y termina **sin modificar** el archivo |

---

## 4. Relación HU - CU
| HU | CU |
|---|---|
| HU-001 Registrar libro | CU-001 |
| HU-002 Editar libro | CU-002 |
| HU-003 Registrar ejemplar | CU-003 |
| HU-004 Dar de baja ejemplar | CU-004 |
| HU-011 Cambiar modalidad | CU-004 |
| HU-005 Listar catálogo | CU-005 |
| HU-006 Buscar libros | CU-005 |
| HU-007 Registrar préstamo | CU-006 |
| HU-008 Registrar devolución | CU-007 |
| HU-009 Préstamos activos | CU-008 |
| HU-010 Préstamos vencidos | CU-008 |
| (RNF-001 a RNF-003, RNF-005, RNF-007) | CU-009 |

**11 HU se cubren con 9 CU.** No hay correspondencia uno a uno: CU-004, CU-005 y CU-008 agrupan dos HU cada uno, y CU-009 nace de requisitos no funcionales.

## 5. Prioridad para la primera versión
| Prioridad | CU | Motivo |
|---|---|---|
| Alta | CU-009, CU-001, CU-003, CU-005, CU-006, CU-007, CU-008 | Flujo mínimo: cargar datos, catálogo con ejemplares, prestar, devolver y consultar |
| Media | CU-002, CU-004 | Mantenimiento del catálogo; no bloquean el préstamo |

## 6. Funcionalidades excluidas de la primera versión
| Excluida | Motivo |
|---|---|
| Eliminar libros | Solo se edita (DEC-006) |
| Reactivar un ejemplar dado de baja | RN-008 |
| Editar o anular un préstamo ya registrado | No solicitado |
| Mostrar días de retraso o avisos al devolver tarde | No solicitado; sin multas |
| Historial de préstamos por estudiante | Sin gestión de estudiantes (DEC-003) |
| Importar datos desde las hojas de cálculo actuales | No solicitado |
| Deshacer operaciones | No solicitado |
| Autenticación, GUI, integraciones, multas, reservas, renovaciones, reportes | `intent.md`, sección 6 |

## 7. Medida de éxito de la experiencia
Las medidas son los criterios CE-1 a CE-5 de `intent.md`, verificados mediante los criterios de aceptación indicados en `requirements.md`, sección 6.
