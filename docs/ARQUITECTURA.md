# Arquitectura de CodeTrace

Java 21, JavaFX, Maven y JUnit 5. Paquete raíz: `com.mmdev.codetrace`.

| Paquete | Responsabilidad |
|---|---|
| app | Inicio, ventana, coordinación y preferencias |
| reference | Referencias de solo lectura, indexación, huellas, progreso global |
| workspace | Reconstrucción virtual, independiente del disco |
| practice | Transcripción, comparación Unicode y reglas de práctica |
| progress | Sesiones .ctrace y persistencia segura |
| ui | Explorador, editor, consultas, grafo y componentes JavaFX |
| commands | Configuración y ejecución explícita de comandos |
| library | Catálogo offline y extracción de recursos versionados |

## Referencias y sesiones

La carpeta real es la referencia de solo lectura. `VirtualWorkspace` conserva la reconstrucción en memoria. `TypingSession` compara ranuras de escritura con el texto original; las omisiones no cuentan como escritura correcta. `SessionArchive` persiste estructura, transcripción, cursor y huellas de referencia; escribe mediante temporal y reemplazo seguro.

`BuiltInLibrary` extrae los recursos offline a una caché versionada y conserva las versiones anteriores para sesiones existentes. El catálogo enumera cada archivo, no cada ejercicio.

## Navegación y rendimiento

`ReferenceTreeIndex` organiza rutas y agregados; `VirtualChildrenIndex` representa los hijos de la reconstrucción. `ExplorerRows` proyecta las filas lógicas; el explorador virtual reutiliza celdas visibles en proyectos grandes. Indexación, búsqueda y proyección costosas se realizan fuera del hilo gráfico y se descartan resultados obsoletos. Las operaciones de expansión no escriben en las referencias. El progreso respeta elegibilidad, filtros y huellas vigentes.

El mapa de dependencias distingue análisis, geometría y navegación. Véase [su comportamiento](MAPA-ESTRUCTURA-DEPENDENCIAS.md).

## Consola y consultas

`CommandRunner` ejecuta procesos solicitados explícitamente, con directorio de trabajo validado y salida acotada. No se ejecutan comandos al abrir archivos o sesiones.

Markdown e imágenes se consultan con rutas locales validadas. Las vistas multimedia y las conversiones opcionales con FFmpeg liberan recursos al cerrar documentos o proyectos. FFmpeg no se redistribuye por defecto.

## Compilación y pruebas

`mvn verify` comprueba el proyecto. `mvn javadoc:javadoc` genera documentación de las clases. Los flujos GitHub Actions validan el código, la biblioteca y el paquete Windows; consulta [los scripts](../scripts/README.md) y la [comprobación manual](QA-WINDOWS.md).
