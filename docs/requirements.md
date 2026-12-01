# Especificación de requisitos

> Actividad 2 · Prompt 3.1 (Iroko, 2026, cap. 3, sec. 3.2). Entrada: `docs/intent.md` v1.1. Proceso y revisión: `review/act-2-requisitos.md`.
> **Versión:** 1.4 · **Estado:** evolución de la Actividad 9, pendiente de revisión del equipo. La versión 1.3 se aprobó el 28/11/2026.

**Definiciones** (de `intent.md`): *Ejemplar* = copia física de un libro; es lo que se presta. *Préstamo activo* = préstamo cuyo ejemplar no ha sido devuelto. *Préstamo vencido* = préstamo activo cuya fecha prevista de devolución es anterior a la fecha actual. *Modalidad* = indica si un ejemplar es *Prestable* o de *Solo consulta* (en sala); es independiente de su estado.

---

## 1. Historias de usuario

### Catálogo

**HU-001 · Registrar libro**
Como bibliotecario, quiero registrar un libro con identificador, título y autor, para incluirlo en el catálogo.
| CA | Criterio de aceptación |
|---|---|
| HU-001-CA1 | Dado un identificador nuevo, título y autor no vacíos, cuando registro el libro, entonces queda en el catálogo y se muestra un mensaje de confirmación |
| HU-001-CA2 | Dado un identificador que ya existe, cuando intento registrar el libro, entonces se rechaza con un mensaje que indica que el identificador ya existe |
| HU-001-CA3 | Dado un campo vacío o solo con espacios, cuando intento registrar el libro, entonces se rechaza indicando el campo faltante |

**HU-002 · Editar libro**
Como bibliotecario, quiero corregir el título o el autor de un libro, para mantener el catálogo sin errores.
| CA | Criterio de aceptación |
|---|---|
| HU-002-CA1 | Dado un libro existente, cuando ingreso un nuevo título y/o autor no vacíos, entonces se actualizan y se muestra confirmación |
| HU-002-CA2 | Dado un identificador que no existe, cuando intento editar, entonces se muestra un mensaje de libro no encontrado |
| HU-002-CA3 | Dado un título o autor vacío, cuando intento guardar, entonces se rechaza y el libro conserva sus datos anteriores |
| HU-002-CA4 | El identificador del libro no puede modificarse (RN-007) |

**HU-003 · Registrar ejemplar**
Como bibliotecario, quiero registrar un ejemplar de un libro con su código, para poder prestarlo.
| CA | Criterio de aceptación |
|---|---|
| HU-003-CA1 | Dado un libro existente, un código nuevo y una modalidad (*Prestable* o *Solo consulta*), cuando registro el ejemplar, entonces queda asociado al libro en estado *Disponible* con la modalidad indicada |
| HU-003-CA2 | Dado un libro que no existe, cuando intento registrar el ejemplar, entonces se muestra un mensaje de libro no encontrado |
| HU-003-CA3 | Dado un código de ejemplar que ya existe (en cualquier libro), cuando intento registrarlo, entonces se rechaza |
| HU-003-CA4 | Dado un código vacío, cuando intento registrarlo, entonces se rechaza |
| HU-003-CA5 | Si no se indica una modalidad válida, el registro se rechaza |

**HU-004 · Dar de baja ejemplar**
Como bibliotecario, quiero dar de baja un ejemplar que ya no está en servicio, para que no se pueda prestar.
| CA | Criterio de aceptación |
|---|---|
| HU-004-CA1 | Dado un ejemplar *Disponible*, cuando lo doy de baja, entonces pasa a estado *Dado de baja* y se muestra confirmación |
| HU-004-CA2 | Dado un ejemplar *Prestado*, cuando intento darlo de baja, entonces se rechaza indicando que tiene un préstamo activo |
| HU-004-CA3 | Dado un ejemplar *Dado de baja*, cuando intento darlo de baja otra vez, entonces se rechaza |
| HU-004-CA4 | Dado un código que no existe, cuando intento darlo de baja, entonces se muestra un mensaje de ejemplar no encontrado |

**HU-011 · Cambiar modalidad de un ejemplar**
Como bibliotecario, quiero cambiar un ejemplar entre *Prestable* y *Solo consulta*, para ajustar qué copias salen de la biblioteca.
| CA | Criterio de aceptación |
|---|---|
| HU-011-CA1 | Dado un ejemplar *Disponible*, cuando cambio su modalidad, entonces queda con la nueva modalidad y se muestra confirmación |
| HU-011-CA2 | Dado un ejemplar *Prestado*, cuando intento cambiar su modalidad, entonces se rechaza indicando que tiene un préstamo activo (RN-012) |
| HU-011-CA3 | Dado un ejemplar *Dado de baja*, cuando intento cambiar su modalidad, entonces se rechaza |
| HU-011-CA4 | Dado un código que no existe, cuando intento cambiar la modalidad, entonces se muestra un mensaje de ejemplar no encontrado |

**HU-005 · Listar catálogo**
Como bibliotecario, quiero ver todos los libros con sus ejemplares y el estado de cada uno, para saber qué está disponible.
| CA | Criterio de aceptación |
|---|---|
| HU-005-CA1 | Cuando listo el catálogo, entonces veo de cada libro: identificador, título, autor, cantidad de ejemplares disponibles **para préstamo** (*Disponible* y *Prestable*) y, de cada ejemplar, su código, estado y modalidad. Los libros se ordenan alfabéticamente por título y sus ejemplares por código |
| HU-005-CA2 | Dado un catálogo sin libros, cuando lo listo, entonces se muestra un mensaje indicando que está vacío |

**HU-006 · Buscar libros**
Como bibliotecario, quiero buscar libros por título o autor, para encontrar rápidamente si hay ejemplares disponibles.
| CA | Criterio de aceptación |
|---|---|
| HU-006-CA1 | Dado un texto de búsqueda, cuando busco, entonces veo los libros cuyo título **o** autor contienen ese texto, sin distinguir mayúsculas de minúsculas, con la misma información de HU-005-CA1 |
| HU-006-CA2 | Dado un texto sin coincidencias, cuando busco, entonces se muestra un mensaje de "sin resultados" |
| HU-006-CA3 | Dado un texto vacío, cuando busco, entonces se rechaza la búsqueda |

### Préstamos

**HU-007 · Registrar préstamo**
Como bibliotecario, quiero registrar el préstamo de un ejemplar a un estudiante, para saber quién lo tiene y cuándo debe devolverlo.
| CA | Criterio de aceptación |
|---|---|
| HU-007-CA1 | Dado un ejemplar *Disponible*, código y nombre del estudiante no vacíos, menos de tres préstamos activos y una fecha prevista igual o posterior a hoy, cuando registro el préstamo, entonces queda activo con fecha de préstamo = hoy y el ejemplar pasa a *Prestado* |
| HU-007-CA2 | Dado un ejemplar *Prestado*, cuando intento prestarlo, entonces se rechaza indicando que ya está prestado (RN-001) |
| HU-007-CA3 | Dado un ejemplar *Dado de baja*, cuando intento prestarlo, entonces se rechaza |
| HU-007-CA4 | Dado un código de ejemplar que no existe, cuando intento prestarlo, entonces se muestra un mensaje de ejemplar no encontrado |
| HU-007-CA5 | Dada una fecha prevista anterior a hoy, cuando intento registrar el préstamo, entonces se rechaza (RN-004) |
| HU-007-CA8 | Dada una fecha prevista igual a hoy (préstamo por el día), cuando registro el préstamo, entonces se acepta |
| HU-007-CA9 | Dado un ejemplar de *Solo consulta*, cuando intento prestarlo, entonces se rechaza indicando que es de consulta en sala (RN-002) |
| HU-007-CA6 | Dada una fecha con formato inválido, cuando intento registrar el préstamo, entonces se rechaza indicando el formato esperado (RNF-006) |
| HU-007-CA7 | Dado el código o el nombre del estudiante vacío, cuando intento registrar el préstamo, entonces se rechaza |
| HU-007-CA10 | Si el estudiante tiene dos préstamos activos puede obtener un tercero. Si tiene tres o más, se rechaza otro préstamo con un mensaje en español. El ejemplar y el historial conservan su estado (RN-013) |

**HU-008 · Registrar devolución**
Como bibliotecario, quiero registrar la devolución de un ejemplar, para que vuelva a estar disponible.
| CA | Criterio de aceptación |
|---|---|
| HU-008-CA1 | Dado un ejemplar *Prestado*, cuando registro su devolución, entonces el préstamo se cierra con fecha de devolución = hoy y el ejemplar pasa a *Disponible* |
| HU-008-CA2 | Dado un ejemplar que no está *Prestado*, cuando intento registrar su devolución, entonces se rechaza indicando que no tiene préstamo activo |
| HU-008-CA3 | Dado un código de ejemplar que no existe, cuando intento registrar la devolución, entonces se muestra un mensaje de ejemplar no encontrado |

**HU-009 · Consultar préstamos activos**
Como bibliotecario, quiero ver los préstamos activos, para saber qué ejemplares están fuera y quién los tiene.
| CA | Criterio de aceptación |
|---|---|
| HU-009-CA1 | Cuando consulto, entonces veo de cada préstamo activo: código del ejemplar, título del libro, código y nombre del estudiante, fecha de préstamo y fecha prevista de devolución, ordenados por fecha prevista de la más antigua a la más reciente |
| HU-009-CA2 | Dado que no hay préstamos activos, cuando consulto, entonces se muestra un mensaje indicándolo |

**HU-010 · Consultar préstamos vencidos**
Como bibliotecario, quiero ver los préstamos vencidos, para contactar a los estudiantes que no han devuelto.
| CA | Criterio de aceptación |
|---|---|
| HU-010-CA1 | Cuando consulto, entonces veo **solo** los préstamos activos con fecha prevista anterior a hoy, con la misma información de HU-009-CA1 |
| HU-010-CA2 | Un préstamo activo cuya fecha prevista es hoy **no** aparece como vencido |
| HU-010-CA3 | Un préstamo ya devuelto **no** aparece como vencido, aunque se haya devuelto tarde |
| HU-010-CA4 | Dado que no hay préstamos vencidos, cuando consulto, entonces se muestra un mensaje indicándolo |

---

## 2. Reglas de negocio
| ID | Regla |
|---|---|
| RN-001 | Un ejemplar puede tener como máximo **un** préstamo activo a la vez |
| RN-002 | Solo se pueden prestar ejemplares en estado *Disponible* y con modalidad *Prestable* |
| RN-003 | La fecha de préstamo y la fecha de devolución son la fecha actual del sistema en el momento del registro |
| RN-004 | La fecha prevista de devolución debe ser **igual o posterior** a la fecha de préstamo. Se permiten préstamos por el mismo día |
| RN-005 | Un préstamo está vencido si está activo y su fecha prevista es anterior a la fecha actual |
| RN-006 | El identificador del libro es único entre libros; el código del ejemplar es único en todo el sistema. Ambos los ingresa el bibliotecario |
| RN-007 | El identificador del libro y el código del ejemplar no se pueden modificar después del registro |
| RN-008 | Un ejemplar solo puede darse de baja si está *Disponible*. El ejemplar dado de baja no se puede prestar ni reactivar y conserva su historial de préstamos |
| RN-009 | Un ejemplar está siempre en uno de estos estados: *Disponible*, *Prestado* o *Dado de baja* |
| RN-010 | Todo ejemplar pertenece a exactamente un libro registrado |
| RN-011 | Identificador, título, autor, código de ejemplar, modalidad, código y nombre del estudiante son obligatorios: no pueden estar vacíos ni contener solo espacios |
| RN-012 | Todo ejemplar tiene una modalidad, *Prestable* o *Solo consulta*, que se asigna al registrarlo. Solo se puede cambiar cuando el ejemplar está *Disponible* |
| RN-013 | Un estudiante puede tener como máximo tres préstamos activos simultáneos. Se identifica por su código. Cuentan los préstamos sin devolución, incluidos los vencidos. Un préstamo deja de contar al registrarse su devolución |

## 3. Permisos
| ID | Permiso |
|---|---|
| PER-001 | El bibliotecario es el único usuario y puede ejecutar todas las funciones. No hay autenticación ni roles (ver `intent.md`, Fuera de alcance) |

## 4. Requisitos no funcionales
| ID | Categoría | Requisito | Cómo se verifica |
|---|---|---|---|
| RNF-001 | Persistencia | Toda operación que modifica datos se guarda en un archivo local antes de mostrar la confirmación; al iniciar, la aplicación carga los datos guardados | Registrar datos, cerrar, abrir y consultar: los datos siguen ahí |
| RNF-002 | Persistencia | Si el archivo de datos no existe al iniciar, la aplicación arranca con catálogo y préstamos vacíos, sin error | Iniciar sin archivo |
| RNF-003 | Confiabilidad | Si el archivo de datos no se puede leer o está dañado, la aplicación informa el problema y termina **sin modificar** el archivo | Iniciar con un archivo alterado |
| RNF-004 | Robustez | Ninguna entrada inválida del usuario provoca un cierre inesperado de la aplicación | Ingresar letras, vacíos y opciones inexistentes en cada menú |
| RNF-005 | Usabilidad | La aplicación funciona con un menú de opciones numeradas, y cada operación termina con un mensaje de confirmación o de error en español | Recorrer cada opción del menú |
| RNF-006 | Usabilidad | Las fechas se ingresan y se muestran en formato DD/MM/AAAA | Ingresar fechas válidas e inválidas |
| RNF-007 | Confiabilidad | Si falla el guardado en el archivo, la operación se cancela, los datos quedan como estaban antes de la operación y se muestra un mensaje de error | Simular un archivo sin permiso de escritura y repetir una operación |

## 5. Restricciones
| ID | Restricción | Origen |
|---|---|---|
| RES-001 | Aplicación de consola | Taller |
| RES-002 | Lenguaje Java | DEC-000 |
| RES-003 | Datos en archivo local; sin servidor de base de datos | DEC-004 |
| RES-004 | Sin autenticación, interfaz gráfica ni integraciones externas | Taller |
| RES-005 | Un solo usuario operando a la vez | `intent.md` R-3 |
| RES-006 | Ejecución local; sin despliegue | Taller |

---

## 6. Cobertura de la intención
| Capacidad (`intent.md`) | Requisitos |
|---|---|
| CAP-1 Libros | HU-001, HU-002, HU-005, HU-006 |
| CAP-2 Ejemplares | HU-003, HU-004, HU-011, RN-012 |
| CAP-3 Estado de ejemplares | HU-005, HU-006, RN-009 |
| CAP-4 Préstamo | HU-007, RN-001 a RN-004, RN-012, RN-013 |
| CAP-5 Devolución | HU-008 |
| CAP-6 Activos y vencidos | HU-009, HU-010, RN-005 |
| CAP-7 Persistencia | RNF-001 a RNF-003, RNF-007 |

| Criterio de éxito | Verificado por |
|---|---|
| CE-1 Disponibilidad en una consulta | HU-006-CA1 |
| CE-2 Rechazo de doble préstamo | HU-007-CA2 |
| CE-3 Vencidos exactos | HU-010-CA1 a CA3 |
| CE-4 Disponible tras devolución | HU-008-CA1 |
| CE-5 Datos conservados | RNF-001 |

## 7. Historial de versiones
| Versión | Fecha | Cambio |
|---|---|---|
| 1.0 | 28/11/2026 | Versión inicial (Prompt 3.1) |
| 1.1 | 28/11/2026 | RN-004: la fecha prevista puede ser igual a la del préstamo (préstamos por el día). Ajuste en HU-007-CA1 y CA5; nuevo HU-007-CA8 (IA-004) |
| 1.2 | 28/11/2026 | Nueva modalidad de ejemplar *Prestable* / *Solo consulta*: HU-003-CA1 y CA5, HU-005-CA1, HU-007-CA9, nueva HU-011, RN-002, RN-011 y nueva RN-012 (DEC-010) |
| 1.3 | 28/11/2026 | Vacíos detectados en la Act. 3: nuevo RNF-007 (fallo de guardado, DEC-011); orden de listados en HU-005-CA1 y HU-009-CA1 (DEC-012) (IA-006) |
| 1.4 | 30/11/2026 | Actividad 9: límite de tres préstamos activos por estudiante (RN-013, HU-007-CA10 y DEC-018) |
