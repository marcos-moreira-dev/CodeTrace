# CodeTrace — CV02: contratos del ciclo de vida
Fecha: 2026-12-13. Diseño aprobado para implementación incremental; no certifica comportamiento ejecutado. Véase CV01-INVENTARIO-RECURSOS.md y POLITICA-CICLO-DE-VIDA-INSTALACION.md.

## Invariantes
CV-C01 Propiedad positiva: cada recurso eliminable debe tener raíz conocida, propietario lógico, usuario, categoría, identidad y evidencia de creación. Prefijo, extensión, edad o ausencia de uso aparente no son pruebas suficientes.
CV-C02 Autoridad mínima: únicamente recursos propios ordinarios dentro de una raíz validada; rechazar enlaces, junctions/reparse points, ancestros redirigidos, escapes, raíces genéricas, ubicaciones de otro usuario y contenido desconocido. Revalidar inmediatamente antes de cada operación. No prometer protección frente a cambios concurrentes sin mecanismo OS verificable.
CV-C03 Preservación: sesiones .ctrace, fuentes de referencia y salidas del usuario son documentos independientes. No eliminar, modificar ni migrar silenciosamente. Los comandos externos no amplían la autoridad del limpiador.
CV-C04 Separación de efectos: no cambiar TypingSession, motor de evaluación, estadísticas, formatos de sesión ni semántica del portable ratificado. Los servicios de audio y multimedia son consumidores y sus errores no alteran progreso.
CV-C05 Concurrencia: limpieza idempotente, coordinada mediante bloqueos por raíz/ejecución; no eliminar recursos en uso por otra instancia o versión. No confiar solo en PID; usar identidad de proceso y bloqueo comprobable. Ante duda conservar.
CV-C06 Transacciones: cierre ordenado antes de borrar, publicación de archivos completos mediante staging/reemplazo, finally en fallos y cancelación, recuperación de temporales propios abandonados; conservar último dato válido.
CV-C07 Trazabilidad: plan de lectura previo con ruta, propietario, causa, tamaño, estado; ejecución solo sobre candidatos revalidados; informe eliminado/omitido/error. No registrar secretos ni contenido de archivos personales.
CV-C08 Privilegios: limpieza de datos por usuario propietario; instalador elevado no infiere que su user.home es el del usuario original. No recorrer perfiles ajenos ni usar Win32_Product.
CV-C09 Compatibilidad: no modificar versión comercial ni identidad del instalador hasta verificar upgrade, asociaciones y preservación de datos. Mantener compatibilidad con catálogo y sesiones anteriores.
CV-C10 Fallo seguro: recursos desconocidos, modificados, inaccesibles, bloqueados o no atribuibles se conservan. No declarar éxito total si quedan residuos de ámbito autorizado.

## Matriz de operaciones
| Recurso | Cierre normal | Recuperación tras fallo | Actualización | Desinstalación normal | Desinstalación completa |
|---|---|---|---|---|---|
| Imagen instalada | conservar | conservar | sustituir por mecanismo de paquete | retirar | retirar |
| Temporales propios verificados | eliminar al liberar | recuperar huérfanos identificados | limpiar si libres | limpiar si libres | igual |
| Caché demostrablemente regenerable sin dependencia | según política | limpiar huérfanos | retirar obsoleta | retirar | retirar |
| Biblioteca con referencias o incertidumbre | conservar | conservar | conservar | conservar con informe | solo decisión informada sobre dependencias + respaldo/recuperabilidad verificada; de lo contrario conservar |
| Preferencias, .ctcmd y exclusiones | conservar | conservar | migrar | conservar | retirar únicamente nodos/archivos propios seleccionados |
| .ctrace externo, referencia, salida de comandos | conservar | conservar | conservar | conservar | conservar |
| FFmpeg externo o perfil WebView no clasificado | conservar | conservar | conservar | conservar | conservar |

## Bibliotecas versionadas: contrato especial
Los .ctrace almacenan ruta absoluta de la referencia. Una sesión guardada en otra unidad o equipo puede ser invisible al inventario. Por tanto, una versión histórica sin referencias conocidas sigue siendo potencialmente dependiente. Para CV04:
1. Registrar catálogo, pack y digest de bytes materializados (incluidas adaptaciones), no solo versión comercial. Mantener manifest versionado y publicación atómica bajo bloqueo.
2. Nunca inferir propiedad de árboles históricos sin manifest verificable. No sobrescribir archivo modificado sin estrategia conservadora (conservar y avisar o copia verificada antes de reparación explícita).
3. Proteger versión vigente, en uso, con comandos/exclusiones o referencias conocidas, cualquier árbol modificado o desconocido. No eliminar automáticamente bibliotecas antiguas solamente porque hay una versión nueva.
4. Retirada explícita de versiones históricas solo con plan, copia verificable y mecanismo para restaurar exactamente ruta/contenido original o resolver la referencia sin alterar .ctrace silenciosamente. Explicar que sesiones externas no pueden inventariarse por completo.
5. Mantener contenido didáctico y layout intactos. No utilizar backup infinito como mecanismo de limpieza: gestionar retención únicamente con consentimiento y no tratar respaldo local como externo.

## Diseño de ejecución
- CV03: raíz privada de temporales de ejecución, subdirectorios por instancia y tarea, marcador de propiedad y bloqueo; migrar audio/media progresivamente, mantener atomicidad de SessionArchive y ProjectCommandStore. Cerrar todos los consumidores antes de liberar archivos. Aislar tests y toolchains; auditoría de cierre/cancelación.
- CV04: manifiestos y planificador de biblioteca conservador; evaluar referencia histórica antes de cualquier limpieza. Separar reparar de retirar.
- CV05: detectar huérfanos solo bajo raíz propia con prueba de identidad, bloqueo y contenido; no adoptar temporales globales antiguos mediante comodines. Informar bloqueo y reintento.
- CV06: diseñar flujo normal/completo en contexto del usuario y empaquetado Windows; jpackage EXE actual, verificar mecanismo MSI subyacente, identidad de upgrade y asociación .ctrace. Portable debe disponer de gestión explícita de sus datos propios sin borrar su carpeta ni proyectos arbitrarios.
- CV07: pruebas unitarias, integración y Windows real. CV08: política MMD documentada, actualizada con evidencia. CV09: publicar únicamente después de aceptación del instalador.
No hace falta crear un framework genérico para todos los productos; compartir contratos, no imponer implementaciones idénticas.

## Criterios de aceptación
A01 Instalación desde cero y arranque en usuario no administrador; rutas con espacios/Unicode.
A02 Portable y versión instalada coexistentes; dos instancias abiertas; actualización con versión histórica referenciada por .ctrace externo.
A03 Cierre normal, error de reproducción, conversión cancelada, fallo de build/test, proceso abruptamente terminado; verificar recursos y ausencia de eliminación fuera de ámbito.
A04 Archivo bloqueado, reparse/junction, ruta padre redirigida, contenido modificado/desconocido, referencias externas y permisos insuficientes: conservar y reportar.
A05 Desinstalación normal conserva preferencias, sesiones y dependencias; completa requiere elección inequívoca, vista previa y protección de documentos. Cancelación no cambia nada.
A06 Centinelas en proyectos, TEMP ajeno y otro perfil; supervivencia de archivos y preferencias de otros productos; comprobar registro/accesos directos/asociación.
A07 Práctica guardada vuelve a abrirse, audio y resaltado conservan comportamiento, no se alteran métricas ni formato.
A08 Registro de recursos antes/después y resultado por categoría; comparar bytes lógicos y espacio observado por separado.
A09 QA Windows de instalador, actualización y desinstalación debe estar aprobada antes de release. Prueba del portable por usuario no equivale a certificación del instalador.

## Decisiones abiertas
D1 Cómo resolver bibliotecas históricas referenciadas externamente sin pérdida de contenido (restauración exacta o resolución versionada); hasta entonces conservar automáticamente.
D2 Implementación Windows concreta de la desinstalación y contexto de usuario, identidad upgrade y UI normal/completa. No agregar acciones elevadas indiscriminadas.
D3 Retención/ubicación de WebView y propiedad efectiva tras observación dinámica.
D4 Política de temporales heredados sin manifiesto: no borrar automáticamente; herramienta explícita con verificación, no parte del startup automático.
