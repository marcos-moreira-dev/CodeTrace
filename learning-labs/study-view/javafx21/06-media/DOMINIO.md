# Visor multimedia

## ¿Qué clase de producto es?

Los medios digitales representan imágenes, audio o video mediante formatos y datos codificados. Un visor selecciona un recurso y utiliza un decodificador o componente de reproducción adecuado.

## Conceptos y flujo

Archivo, formato, reproducción, duración, estado, controles. Seleccionar → cargar → reproducir o consultar → detener.

## Reglas del dominio

Un formato no garantiza que exista códec compatible; manejar recursos ausentes o errores; separar reproducción de navegación.

## Qué representa este arquetipo

MediaApp genera una imagen inicial con WritableImage, utiliza ImageView para PNG/JPEG y MediaPlayer/MediaView para otros archivos seleccionados. Play y Pause actúan sobre el reproductor existente; stop libera sus recursos mediante dispose cuando se cambia de medio o se cierra la aplicación. La extensión no garantiza compatibilidad; los errores se muestran en la barra de estado. No hay edición multimedia.

![Resultado real del arquetipo](resultado.png)

[Orden de construcción](BUILD_ORDER.md) · La captura es evidencia del arquetipo, no una imagen conceptual externa.

Este documento se consulta antes de BUILD_ORDER.md. No es un ejercicio de mecanografía.
