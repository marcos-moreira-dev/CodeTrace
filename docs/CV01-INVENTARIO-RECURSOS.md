# CodeTrace — CV01: inventario y propiedad de recursos
Fecha: 2026-12-13. Baseline: 07c7bd657ba9e4d2d046ba6acb5ddc424c8f2f5d.
Estado: inventario estático de los principales productores revisado; constatación dinámica Windows y barrido exhaustivo de pruebas/scripts pendientes. No se ejecutó limpieza.

## Evidencia y límites
Se revisaron productores de archivos, preferencias, servicios multimedia, cierre, almacenamiento, empaquetado y diagnóstico. El informe de saneamiento local del 13/12/2026 registró 14 bibliotecas archivadas y cuatro conservadas (v1, v8, v21, v26); la biblioteca activa entonces era v26. No incorporar rutas personales ni suponer que el número de versión implica antigüedad. El informe no cubría todas las sesiones externas.
La versión de catálogo es distinta de la versión comercial. No asumir que la aplicación actual usa la misma versión que un ejecutable anterior.

## Inventario
| ID | Recurso / ubicación lógica | Productor o consumidor verificado | Propiedad y vida | Acción objetivo |
|---|---|---|---|---|
| R01 | Imagen instalada o portable: ejecutable, app/, runtime/, licencias, herramientas incluidas | scripts/package-windows.ps1 | paquete privado; instalación | instalador gestiona su propia imagen; portable solo su copia identificada |
| R02 | Menú Inicio, acceso directo, asociación .ctrace, registro de instalación | package-windows.ps1: jpackage --win-menu --win-shortcut --file-associations | instalación Windows | retirar mediante paquete registrado, sin afectar asociaciones ajenas |
| R03 | user.home/.codetrace/practice-library/<CATALOG_VERSION>/<pack> | library/BuiltInLibrary.java | referencia empaquetada con identidad y posibles datos externos; persistente | conservar activas, modificadas, desconocidas o potencialmente referenciadas; retirada solo probada o explícita |
| R04 | user.home/.codetrace/commands/<hash>.ctcmd | commands/ProjectCommandStore.java | configuración personal persistente | conservar en actualización y desinstalación normal |
| R05 | .commands-*.tmp junto a R04 | ProjectCommandStore.save | transacción de guardado | finally actual; recuperación selectiva si se acredita que no está en uso |
| R06 | nodos Java Preferences de app, commands, reference | app/AppSettings.java, EditorAppearance.java, CodeTraceApp.java, commands/CommandWarningPreferences.java, reference/ProgressExclusions.java | preferencias, exclusiones por raíz, reglas de práctica | preservar por defecto; reset explícito de nodos propios, no de toda JavaSoft |
| R07 | .ctrace en destino elegido por usuario | progress/SessionArchive.java, CodeTraceApp | documento personal; independiente | nunca borrar durante uninstall, ni buscar por extensión en todo el equipo |
| R08 | .codetrace-*.tmp junto al destino R07 | SessionArchive.save | transacción; puede contener datos recuperables | finally actual; no barrer carpetas externas; recuperación local dirigida y consentida |
| R09 | java.io.tmpdir/codetrace-cue-*.wav y codetrace-success-*.mp3 | sound/TypingSounds.java, CompletionSound.java | audio descartable por ejecución | close explícito ya implementado; deleteOnExit fallback; aislamiento y recuperación pendientes |
| R10 | java.io.tmpdir/codetrace-fullmedia-* y codetrace-ffmpeg-errors-* | media/MediaTranscoder.java, ui/ReferenceMediaPane.java | conversión temporal por tarea/pestaña | cancelar, esperar proceso/decoder, eliminar; no tocar origen |
| R11 | java.io.tmpdir/codetrace-hls-* | media/OnDemandHlsVideo.java | segmentos, servidor loopback y procesos por vista | cerrar servidor, trabajadores y FFmpeg antes de limpiar |
| R12 | perfil de JavaFX WebView (ruta efectiva por verificar) | ui/MarkdownPracticePane.java, ReadOnlyMarkdownPane.java, ReferenceMediaPane.java | caché y almacenamiento WebView pueden mezclarse | registrar ruta efectiva, separar regenerable/persistente; no borrar perfil desconocido |
| R13 | user.home/.codetrace/tools/ffmpeg y binarios externos en PATH o propiedad codetrace.ffmpeg | MediaTranscoder.executable | herramienta posiblemente instalada por usuario | conservar salvo propiedad privada demostrada y elección adecuada |
| R14 | archivos reales del proyecto, salida de comandos autorizados | commands/CommandRunner.java | fuera de autoridad de limpieza | detener solo procesos propios; no borrar salidas ni proyectos |
| R15 | target/, dist/, reports/, recursos de fuentes/emojis preparados | scripts/package-windows.ps1, diagnostico.ps1, preparar-fuentes.ps1, preparar-emojis.ps1 | desarrollo, evidencia y distribución | separar de usuario final; no borrar evidencia ni fuentes por rutina |
| R16 | codetrace-toolchains-*.xml y codetrace-twemoji-*.zip en TEMP | package-windows.ps1, preparar-emojis.ps1 | temporales de build | try/finally incluso si falla; no barrer TEMP global |
| R17 | temporales de pruebas (p. ej. codetrace-smoke-*) | CodeTraceAppSmokeTest y suite por auditar | ejecución de prueba | @TempDir o cleanup finally; preferencias de prueba aisladas |
| R18 | estado virtual, trabajos de escaneo, consola, reproductores | CodeTraceApp, DocumentTabs, ReferenceMediaPane, CommandRunner | memoria/procesos | liberar ordenadamente sin modificar estado guardado |

## Hallazgos técnicos
- SessionArchive.State conserva referenceRoot y lo serializa; CodeTraceApp restaura esa ruta. No existe evidencia de un índice exhaustivo de todos los .ctrace externos. La ausencia de comandos/exclusiones no prueba ausencia de dependencia.
- BuiltInLibrary.open materializa bytes del recurso (incluye adaptaciones) y sobrescribe discrepancias en archivos esperados. ensureDirectory protege directorios inmediatos y materialize valida límites; falta verificar ancestros, junctions y preservar contenido modificado antes de reemplazar. No adoptar una política de eliminación por nombre vN.
- R05/R08 ya usan reemplazo de archivo temporal y finally; conservar esa semántica. No aplicar recuperación automática a ubicaciones de usuario externas.
- La limpieza de sonido ya fue mejorada en el baseline. deleteOnExit no garantiza limpieza tras cierre abrupto; no convertir la solución en un recolector global por prefijo.
- ReferenceMediaPane.dispose cancela conversiones y cierra streaming. CodeTraceApp cierra audio, consola y escáneres en la solicitud de cierre, pero debe verificar cierre de todas las pestañas y carreras de tareas; HLS cancela ejecutores sin espera explícita previa al borrado.
- package-windows.ps1 elimina su XML de toolchain al final, no en finally envolviendo toda la operación. Se genera un EXE jpackage (no un MSI publicado directamente), sin acción explícita de limpieza de datos en el script revisado.
- WebView usa el perfil por defecto en las clases revisadas; el informe local detectó un directorio Roaming asociado, pero la ruta y su contenido efectivo deben confirmarse por versión, usuario y modo de ejecución.
- No se ha validado exhaustivamente todo script, plugin nativo, dependencia, ni toda la suite de pruebas. El inventario no es autorización de borrado.

## Cierre pendiente de CV01
Con usuario Windows de QA y home aislado, obtener diferencias antes/después de arrancar, abrir biblioteca, guardar sesión, probar sonidos, vistas Markdown y multimedia, ejecutar comando controlado, cerrar y cancelar. Registrar rutas y nodos de registro realmente escritos, no datos personales. Probar portable y paquete instalado por separado. Revisar todos los productores de temporales en pruebas y scripts. Contrastar con este inventario y ampliar antes de habilitar desinstalación.
