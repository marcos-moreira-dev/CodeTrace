# Laboratorios independientes de CodeTrace
Primera entrega experimental. Abrir cada carpeta como proyecto de referencia en CodeTrace, no modificar los originales. Todavía no están incorporados al catálogo offline v15.
- javaFX21: inspector, workspace y monitor técnico; aplicaciones pequeñas con estética de escritorio clásica, Java 21, sin Spring ni SQL.
- postgresql18: SQL autónomo, datos ficticios reproducibles, consultas y comprobaciones; no Spring.
- spring-boot4: API independiente, almacenamiento en memoria; no es un backend empresarial terminado.
- [Cómo construir software](COMO_CONSTRUIR_SOFTWARE.md)
- [Auditoría del catálogo existente](AUDITORIA-ORDEN.md)
Ejecutar desde una copia local: `powershell -NoProfile -ExecutionPolicy Bypass -File scripts/test-learning-labs.ps1` desde la raíz del repositorio. Docker solo para SQL; abrir Docker Desktop antes de las pruebas. El script conserva la imagen descargada para evitar descargas repetidas; elimina el contenedor y su volumen anónimo al finalizar. No usa prune. JavaFX se compila y se prueba su lógica sin GUI; abrir cada arquetipo manualmente con los comandos de su guía. Spring se comprueba con pruebas HTTP en memoria. La auditoría del catálogo es estructural, no certifica órdenes inferidos. Los cinco arquetipos adicionales (explorador, registros, multimedia, editor gráfico, configuración) quedan fuera de esta primera entrega.
