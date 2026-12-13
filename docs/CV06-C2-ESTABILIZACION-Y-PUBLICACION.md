# CV06-C2 / CV07 — estabilización y puerta de publicación
Baseline 7dd4fb2b81ecd024b1f7fafac243f37e23fe8dac. El run 49122440610 pasó instalación, actualización sintética 0.6.0→0.6.1, desinstalación y centinelas. Verify 49122506222 falló antes de compilar por HTTP 429 de Maven Central; portable 49122506214 falló por bloqueo del diario inmediatamente después de halt en Windows (341 pruebas, 1 fallo, 11 omitidas). La regresión gráfica y diagnósticos Windows pasaron. La causa exacta del bloqueo no está certificada; se amplía la prueba con sondeo acotado de 10 segundos, manteniendo la exigencia de clasificación EXTERNAL_CONSUMER_UNRESOLVED. Un bloqueo permanente sigue siendo fallo.
RuntimeTempFiles registra journalFaulted ante fallo de inicialización o escritura, impide nuevas creaciones y no borra ni sella un diario parcial. Los recursos no comprobados quedan retenidos. No se implementa limpieza de ámbitos históricos dudosos.
Release workflow exige éxito del lifecycle MSI en SHA exacto de main (se puede disparar manualmente), más confirmación explícita de revisión de ciclo de vida. No es certificación automática de EXE o eliminación completa.
## Pendientes de aceptación
- EXE oficial: instalación, lanzamiento, asociación .ctrace, accesos directos, desinstalación; usuario estándar y rutas Unicode.
- Actualización desde instalador comercial previo real, no solo MSI sintético; identidad y recuperación.
- Windows reparse/junction, procesos concurrentes, WebView y permisos; verificar datos de otros productos.
- Limpieza efectiva de caché propia y temporales huérfanos verificables; selección completa de datos personales propios con protección de documentos externos.
- Validación visual de menús de mantenimiento y respaldo/retorno histórico. No exponer retirada interna hasta comprobar seguridad.
