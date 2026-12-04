# JavaFX 21 — ocho arquetipos de escritorio

Ocho aplicaciones pequeñas, independientes, con una estética común de escritorio clásico (inspirada en XP/7, sin copiar sus recursos). No requieren SQL, Spring ni Docker. Cada una enseña un tipo de producto reconocible en Windows, Linux y otros escritorios. Comparten únicamente Maven, CSS y una utilidad de captura.

| Arquetipo | Responsabilidad | Clase de entrada |
| --- | --- | --- |
| Inspector de objetos | Examinar propiedades de una selección. El ejemplo lee archivos. | `labs.inspector.InspectorApp` |
| Workspace técnico | Coordinar documentos abiertos y navegación. | `labs.workspace.WorkspaceApp` |
| Explorador de archivos | Navegar contenedores, rutas y listas. | `labs.explorer.ExplorerApp` |
| Monitor técnico | Representar una señal periódica. Los datos son sintéticos, no procesos reales. | `labs.monitor.MonitorApp` |
| Gestor de registros | Editar entidades simples en memoria. | `labs.records.RecordsApp` |
| Visor multimedia | Visualizar imágenes y reproducir medios locales compatibles. | `labs.media.MediaApp` |
| Editor gráfico | Dibujar en un lienzo mediante el ratón. | `labs.drawing.DrawingApp` |
| Gestor de configuración | Editar y exportar preferencias. El formulario no cambia el tema de la propia ventana. | `labs.settings.SettingsApp` |

Cada paquete contiene BUILD_ORDER.md. Ejecutar desde esta carpeta con Java 21 y Maven: `mvn test` y `mvn "-Dmain.class=labs.inspector.InspectorApp" javafx:run` (cambiar la clase de entrada para cada programa). Cerrar manualmente al acabar.

## Capturas reales

Desde la raíz del repositorio, ejecutar `powershell -NoProfile -ExecutionPolicy Bypass -File scripts/capture-javafx-archetypes.ps1`. Se abren las ocho aplicaciones una por una; JavaFX captura los píxeles de la escena real después del layout, sin inventar imágenes ni capturar el escritorio privado. No incluye el marco nativo de la ventana. Cada aplicación se cierra sola. Los PNG se guardan en `screenshots/` y también en un ZIP de retroalimentación. Revisa las imágenes y conserva las ocho PNG versionadas. La carpeta inicialmente contiene solo el índice: las capturas reales aún no están generadas.

## Límites didácticos

El monitor simula carga; no analiza procesos del SO. El explorador lista como máximo 100 entradas en forma no recursiva. El gestor de registros usa memoria; el gestor de configuración exporta propiedades sin aplicar globalmente un tema. El visor depende de los códecs que admite JavaFX; la imagen incluida es una prueba de color. Las aplicaciones son ejemplos, no productos listos para producción. Las pruebas automáticas no sustituyen la inspección visual.
