# Aceptación final — CodeTrace 0.4.0

La candidata no sustituye v0.3.5 hasta completar estos pasos. No se necesitan Docker, Maven ni Node para la aceptación de la aplicación portable; las pruebas de desarrollo se realizan por separado en CI.

## Evidencia automática

Para el **mismo SHA**: Verify (Maven, GUI, Javadoc y diagnóstico Windows), Verify practice curriculum (regresión representativa de 14 lenguajes), Learning labs and study assets (SQL, JavaFX, Spring, TypeScript, recursos y QA) y Windows portable package (JAR, ZIP, runtime, licencias, iconos, instalador y hashes).

La prueba StudyGuideSmokeTest abre una guía empaquetada, espera WebView, verifica la imagen local y cambia a fuente; después abre SQL como práctica. Sus capturas son de un proyecto de prueba en Linux, no sustituyen las capturas canónicas de JavaFX en Windows.

## Prueba en Windows real

1. Descarga el ZIP portable de la ejecución aprobada, comprueba el SHA-256 y descomprímelo en una carpeta nueva. No reemplaces tu instalación actual.
2. Ejecuta CodeTrace.exe. Comprueba que Acerca de indica 0.4.0-SNAPSHOT.
3. Abre la biblioteca Java: 244 fuentes y 86 guías. Abre una guía de AVL; debe verse su diagrama sin conexión. Fuente/Renderizado y zoom deben funcionar. No debe cambiar el progreso al leer la guía.
4. Abre TypeScript: 125 fuentes y 69 guías. Abre un archivo de código y comprueba una práctica breve.
5. Comprueba que el selector tenga 17 entradas (14 lenguajes y 3 tecnologías). Abre JavaFX 21 (8 proyectos), PostgreSQL 18 (10 unidades) y Spring Boot 4 (6 proyectos) por separado. Cada colección debe abrir GUIA.md en modo consulta. En JavaFX entra directamente a 01-inspector y abre BUILD_ORDER.md y resultado.png. Comprueba que la guía explique su orden de construcción. En PostgreSQL abre 06-joins/exercise.sql como práctica; en Spring Boot abre 06-modular-monolith y revisa inventory y orders. No deben aparecer las carpetas intermedias src/main/java en estos proyectos.
6. Abre una **copia** de una sesión antigua cuyo proyecto original siga disponible. Comprueba el progreso, el árbol y el mapa guardado. No guardes encima de tu única sesión.
7. Comprueba cerrar/reabrir pestañas, búsqueda, temporizador y restauración de sesión. Las operaciones automáticas no deben modificar referencias.
8. Si el portable funciona, el instalador es una prueba adicional separada: evita reemplazar la instalación estable hasta aceptar la candidata. Verifica asociación .ctrace e icono de sesión.

## Registro

Anota SHA, sistema, resultado de cada paso y cualquier problema reproducible. Si necesitas enviar evidencia, no incluyas rutas personales ni capturas ajenas a CodeTrace. Para diagnóstico desde una copia del código existe scripts/test-v040.ps1; -NoApp omite la interfaz y -SkipDocker evita repetir SQL.

La caché v18 no borra v15, v16 ni v17. Una sesión antigua requiere que su ruta de referencia siga existiendo; no se garantiza portabilidad automática entre computadoras. No borres cachés ni sesiones personales durante la aceptación.

## Publicación

Solo tras la aceptación: confirmar notas y licencias, convertir el POM a versión 0.4.0, verificar nuevamente, fusionar mediante revisión, y ejecutar manualmente Publish reviewed CodeTrace Windows release sobre main indicando 0.4.0 y la confirmación. El flujo comprueba el SHA exacto y no elimina ramas ni sobrescribe releases existentes.
