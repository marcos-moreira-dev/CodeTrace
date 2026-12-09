# Preferencias de escritorio

## ¿Qué clase de producto es?

Una aplicación de escritorio suele separar datos del usuario de preferencias de funcionamiento y apariencia. La configuración permite adaptar su comportamiento sin reescribir el programa.

## Conceptos y flujo

Preferencia, valor, predeterminado y persistencia. Consultar → modificar → exportar o restaurar.

## Reglas del dominio

No confundir ajustes con permisos. Los sistemas completos validan al cargar y aplicar; este ejemplo solo edita y exporta valores.

## Qué representa este arquetipo

SettingsApp edita valores mediante ComboBox, CheckBox y Spinner de 10 a 24; AppSettings los representa. Save as exporta las claves theme, showStatus y fontSize a un archivo Properties. Restore defaults restablece Classic, 12 y true. No importa configuraciones ni aplica los cambios de apariencia a la propia ventana; no gestiona secretos.

![Resultado real del arquetipo](resultado.png)

[Orden de construcción](BUILD_ORDER.md) · La captura es evidencia del arquetipo, no una imagen conceptual externa.

Este documento se consulta antes de BUILD_ORDER.md. No es un ejercicio de mecanografía.
