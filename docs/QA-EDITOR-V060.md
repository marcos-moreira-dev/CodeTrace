# CodeTrace 0.6.0 — aceptación del editor

## Estado y alcance

La rama feat/editor-ergonomics-20261204 parte de la candidata del facturador.
Verify #2077 (commit b79806201a4c584f1661a6399747945484a2df68) pasó en Linux y Windows, incluyendo Maven, arranque gráfico, integración de colecciones y Javadoc. Los cambios posteriores requieren su propia verificación.

El editor incorpora tres paletas y delimitadores contextuales aproximados. Python se limita a pares explícitos. No hay análisis semántico, sombreado de bloques ni cambios al formato .ctrace.

## Auditoría del contenido heredado

- Revisión de formato básica sobre 35 hojas CSS de los 16 arquetipos Angular y nueve hojas CSS del facturador: no se encontraron reglas comprimidas en una línea, declaraciones múltiples en una línea ni tabulaciones iniciales mediante los criterios usados. No equivale a una revisión semántica ni exhaustiva de todas las colecciones del repositorio. Conservar el código y las capturas existentes.
- DrawingApp ya establece status.setMaxWidth(Double.MAX_VALUE). Confirmar el resultado en una nueva captura; no repetir el cambio.
- La galería histórica de JavaFX contiene ocho escenas reales de Windows sin marco nativo. Las nuevas evidencias deben incluir la decoración de ventana, sin sustituir el origen histórico hasta revisar los resultados.
- El facturador contiene RESULTADOS.md con veinte capturas de aplicación, PDF y XML de práctica y un manifiesto de 31 hashes. Verificar integridad con scripts/verify-study-evidence.py. No presentar estas pruebas como homologación tributaria.
- Pendiente: revisión visual de las capturas nativas, auditoría de otras hojas CSS y evaluación de evidencias adicionales del dominio cuando aporten valor.

## Aceptación manual en Windows (solo cuando haya candidato validado)

Usar primero el ZIP portable de la rama, en una carpeta nueva, sin reemplazar la instalación estable. Mantener copia de las sesiones de práctica existentes. Ejecutar estas comprobaciones en archivos de prueba:

1. Abrir Preferencias → Editor. Cambiar entre Clásico, Oscuro y Nord; comprobar que el explorador y las barras generales conservan su aspecto.
2. Probar cada paleta en Java, CSS y HTML; distinguir aciertos, errores, pendientes, comentarios y cursor.
3. Escribir dentro de dos bloques anidados; comprobar que solo se señala el par activo. Mover el cursor con flechas y alternar el modo junto al delimitador.
4. Probar cadenas y comentarios con llaves, etiquetas de cierre explícito y elementos HTML vacíos. En Python, comprobar listas, diccionarios y paréntesis. No esperar resaltado de la indentación.
5. Desactivar y reactivar delimitadores; cambiar color. Verificar que los errores conservan su color y que el progreso, el texto introducido y el cursor no cambian al aplicar una paleta.
6. Cambiar de pestaña, abrir una sesión anterior, variar tamaño y teclado; cerrar y reabrir para comprobar persistencia.
7. Verificar fluidez en archivos grandes, scroll y foco. Comparar con el comportamiento anterior.
8. Abrir las guías de JavaFX, Angular y facturador; visualizar las evidencias y localizar PDF/XML de práctica. Confirmar que las referencias siguen intactas.

Registrar pasos, resultado esperado/obtenido, capturas y diagnóstico. No publicar release ni fusionar main antes de aceptación.

## Retroalimentación de aceptación en Windows — 4 de diciembre de 2026

El usuario confirmó que la apariencia general funciona bien, pero JavaFX / 01-inspector/classic.css se abre en modo de consulta. Causa: PracticeEligibility reservaba CSS y HTML exclusivamente a las colecciones Angular y facturador. La corrección habilita CSS (también SCSS/LESS reconocidos) y HTML en cualquier proyecto principal, independientemente de marcadores. XML, JSON, SVG, archivos binarios y guías reservadas conservan su tratamiento anterior; las carpetas de consulta continúan siendo solo lectura. El cálculo de avance puede aumentar su denominador al reconocer CSS/HTML; no se modifica el formato de sesión ni el código original. La regresión debe abrir classic.css en el editor, mecanografiar su primera regla, mostrar ambas llaves y preservar el original. No se declara aprobado hasta completar CI y la nueva prueba del usuario.
