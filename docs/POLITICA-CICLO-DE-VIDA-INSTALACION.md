# Política MMD: ciclo de vida de instalación (obligatoria)

## Alcance
Todo producto de escritorio distribuido por MMD debe acreditar instalación, actualización y desinstalación. La política es transversal; este repositorio registra su aplicación a CodeTrace.

- Inventariar rutas propias, binarios, runtimes privados, accesos directos, asociaciones, claves de registro propias, cachés y datos persistentes.
- Desinstalación normal: retirar los componentes instalados y todo dato regenerable que pertenezca al producto, incluyendo cachés de versiones anteriores. No borrar archivos externos, proyectos personales ni dependencias compartidas.
- Desinstalación completa: ofrecer una elección explícita para eliminar también preferencias, sesiones y datos persistentes propios. Identificar qué se elimina y advertir de la pérdida de progreso. Conservar datos personales por defecto; nunca recorrer directorios de otros usuarios indiscriminadamente.
- Actualización: conservar las sesiones y proyectos; gestionar las versiones antiguas de recursos. No borrar una biblioteca si una sesión la referencia, si contiene archivos modificados por el usuario o si otra instalación la necesita. Migrar o conservar bajo control y ofrecer retirada explícita cuando sea seguro.
- No seguir enlaces simbólicos ni junctions durante la limpieza. Validar el ámbito y la identidad del usuario que posee los datos. Los errores de eliminación deben comunicarse y no declararse éxito total.
- Portable: documentar la ubicación de datos y ofrecer limpieza explícita sin borrar la carpeta de proyectos.
- La publicación del instalador requiere evidencia Windows: instalación limpia, uso real, actualización, desinstalación normal y completa, verificación de residuos y de supervivencia de archivos centinela externos. Probar también perfiles no administrativos, espacios y caracteres Unicode en rutas, archivos bloqueados y cancelación.

## Diagnóstico CodeTrace, 2026-12-12
`BuiltInLibrary()` utiliza `user.home/.codetrace/practice-library/CATALOG_VERSION`.
El empaquetado EXE actual invoca jpackage/WiX sin una acción explícita para limpiar el árbol generado durante la ejecución. No se ha verificado que los directorios históricos sean exclusivamente regenerables: pueden contener referencias de sesiones o cambios del usuario.

Pendiente antes de publicar un instalador corregido:
1. Inventariar todas las rutas y separar recursos regenerables de información personal.
2. Diseñar una acción de desinstalación Windows con el contexto del propietario correcto; evitar ejecutar limpieza de perfiles mediante una acción elevada indiscriminada. Mantener identidad de actualización compatible.
3. Implementar selección normal/completa y limpieza segura de versiones; preservar progreso durante actualizaciones.
4. Ejecutar las pruebas de aceptación indicadas arriba. No dar por corregido el instalador hasta contar con evidencia.

## Modo de lectura
Checkbox transversal AppControls en toolbar: «Resaltar caracteres mecanografiados», activado al abrir la aplicación. Al desactivarlo se presentan los colores de sintaxis sin fondos de estados ni marcas pendientes/caret de práctica. Se mantienen el texto de referencia, el progreso, la sesión, las estadísticas y la búsqueda; los delimitadores continúan como ayuda visual según sus ajustes. Aplica a editores abiertos y nuevos, incluyendo pestañas Markdown de práctica. Al reactivar, reaparecen las marcas existentes.

QA: cubrir correctos, incorrectos, omitidos, pendientes, comentarios, tema claro/oscuro, varias pestañas, Markdown y sesión guardada; comprobar que alternar no cambia estado ni métricas. Revisar espacio de toolbar con ventanas estrechas.

## Diseño CV01/CV02 (2026-12-13)
- [Inventario de recursos y límites](CV01-INVENTARIO-RECURSOS.md).
- [Contratos y criterios de aceptación](CV02-CONTRATOS-CICLO-DE-VIDA.md).
El inventario estático y el diseño no autorizan borrado ni certifican un instalador. La validación dinámica Windows queda abierta. Las sesiones externas requieren protección aun cuando no se encuentren referencias locales.

## Evidencia de aplicación — diciembre de 2026
- El MSI de QA pasó instalación y desinstalación (run 49081168191), y la actualización sintética entre paquetes de la misma imagen pasó (run 49122440610). No se certifica con ello el EXE comercial ni la migración de versiones históricas reales.
- El portable y Verify de e3db7ea pasaron; existe respaldo/restauración de preferencias globales y bibliotecas/comandos seleccionados, sin sobrescribir datos distintos. La retirada reversible interna no libera espacio físico ni autoriza eliminación.
- La desinstalación completa no equivale a borrar documentos del usuario: la matriz CV02 prevalece. Sesiones externas, fuentes y archivos desconocidos se conservan incluso con selección completa. Las rutas históricas y los datos no verificables se mantienen e informan hasta demostrar recuperación y autoridad.
- La publicación exige resultado MSI de ciclo de vida sobre el SHA exacto de main y ratificación explícita de revisión Windows, además de verificaciones existentes. No ratificar si quedan criterios obligatorios sin cubrir.
