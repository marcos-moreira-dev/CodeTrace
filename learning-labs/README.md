# Laboratorios independientes de CodeTrace

Abrir cada carpeta como proyecto de referencia en CodeTrace. No modificar originales. La colección aparece por separado en la biblioteca offline de CodeTrace; los 14 paquetes anteriores conservan su número de fuentes; las referencias nuevas se extraen en la caché v16. Los laboratorios se extraen con sus rutas relativas y recursos.

- [JavaFX 21](javaFX21/README.md): ocho arquetipos pequeños de escritorio clásico, sin Spring ni SQL.
- [PostgreSQL 18](postgresql18/BUILD_ORDER.md): diez unidades de SQL autónomo, datos ficticios y comprobaciones, sin Spring.
- [Spring Boot 4](spring-boot4/BUILD_ORDER.md): seis proyectos backend independientes, sin base de datos ni frameworks frontend.
- [Criterio editorial: programar sin IA](CRITERIO-DIDACTICO.md).
- [Cómo construir software](COMO_CONSTRUIR_SOFTWARE.md).
- [Auditoría estructural del catálogo](AUDITORIA-ORDEN.md).

## Verificación

Desde la raíz: `powershell -NoProfile -ExecutionPolicy Bypass -File scripts/test-learning-labs.ps1`. Docker solo se necesita para el SQL; el contenedor y su volumen anónimo se eliminan al finalizar. Se conserva la imagen descargada. No se ejecuta prune.

Para abrir, capturar y cerrar automáticamente las ocho ventanas: `powershell -NoProfile -ExecutionPolicy Bypass -File scripts/capture-javafx-archetypes.ps1`. Este segundo script no usa Docker. Genera los PNG reales y un ZIP con la galería y los logs, sin modificar los originales incorporados a la biblioteca. Las ocho capturas originales de Windows ya están [incluidas](javaFX21/screenshots/README.md) y verificadas por SHA-256. No se regeneran para cada prueba.

La auditoría del catálogo es estructural y no certifica órdenes inferidos ni la complejidad semántica de todos los ejercicios.

Para combinar las pruebas de los laboratorios y la regresión del motor en un ZIP de la ejecución actual, usa `powershell.exe -NoProfile -ExecutionPolicy Bypass -File scripts/test-v040.ps1` desde la raíz. Los archivos viejos no se incluyen en el informe nuevo.
