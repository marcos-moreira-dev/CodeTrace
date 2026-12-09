# JavaFX 21 — aplicaciones de escritorio

Ocho aplicaciones independientes. Cada proyecto tiene `src/` para las clases, `resources/` para el CSS de ejecución y `docs/` para las guías, diagramas y capturas. El POM permanece en la raíz. El auxiliar `src/_soporte/PreviewCapture.java` conserva la reproducción de la prueba original. Inspector y Explorer mantienen `demo-files/` en la raíz porque el programa lee esas rutas relativas. No requiere SQL, Spring Boot ni Docker.

## Proyectos de aprendizaje

1. [Inspector de objetos](01-inspector/docs/BUILD_ORDER.md)
2. [Workspace técnico](02-workspace/docs/BUILD_ORDER.md)
3. [Explorador de archivos](03-explorer/docs/BUILD_ORDER.md)
4. [Monitor técnico](04-monitor/docs/BUILD_ORDER.md)
5. [Gestor de registros](05-records/docs/BUILD_ORDER.md)
6. [Visor multimedia](06-media/docs/BUILD_ORDER.md)
7. [Editor gráfico](07-drawing/docs/BUILD_ORDER.md)
8. [Gestor de configuración](08-settings/docs/BUILD_ORDER.md)

En el árbol de la izquierda, abre primero `docs/DOMINIO.md` y luego `docs/BUILD_ORDER.md` de la carpeta elegida: explica cómo reconstruir el programa desde una carpeta vacía. No necesitas copiar todos los proyectos a la vez. Los archivos de la biblioteca son referencias inmutables; practica sobre una copia o en el espacio virtual de CodeTrace.

## Contexto conceptual de cada aplicación

- [Inspector de archivos](01-inspector/docs/DOMINIO.md)
- [Espacio de trabajo de un editor](02-workspace/docs/DOMINIO.md)
- [Explorador de archivos](03-explorer/docs/DOMINIO.md)
- [Monitor de datos temporales](04-monitor/docs/DOMINIO.md)
- [Gestor de registros](05-records/docs/DOMINIO.md)
- [Visor multimedia](06-media/docs/DOMINIO.md)
- [Editor gráfico y lienzo digital](07-drawing/docs/DOMINIO.md)
- [Preferencias de escritorio](08-settings/docs/DOMINIO.md)

## Resultados con decoración nativa

Cada proyecto conserva resultado.png (escena Windows histórica) y añade resultado-ventana-nativa.png (ventana real en Linux/Openbox). Las capturas nuevas incluyen minimizar, maximizar y cerrar.

- [01-inspector](01-inspector/docs/resultado-ventana-nativa.png)
- [02-workspace](02-workspace/docs/resultado-ventana-nativa.png)
- [03-explorer](03-explorer/docs/resultado-ventana-nativa.png)
- [04-monitor](04-monitor/docs/resultado-ventana-nativa.png)
- [05-records](05-records/docs/resultado-ventana-nativa.png)
- [06-media](06-media/docs/resultado-ventana-nativa.png)
- [07-drawing](07-drawing/docs/resultado-ventana-nativa.png)
- [08-settings](08-settings/docs/resultado-ventana-nativa.png)
