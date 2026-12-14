# AA01 — Auditoría antiandamio técnico de CodeTrace
Fecha: 2026-12-13. Corrección de producto solicitada tras reinstalación local del candidato 0.6.1.
## Regla
Una capacidad interna no implica que deba existir una acción en el producto. Exponer acciones únicamente cuando responden a una tarea del usuario, con términos de su dominio y una decisión comprensible. Diagnóstico de propiedad, manifiestos, diarios, estado de leases, inventarios de temporales y carpetas internas pertenecen a QA/soporte. No introducir menús ocultos ni añadir otro framework para acceder a ellos.
## Revisión del menú real y decisiones
| Superficie previa | Decisión |
|---|---|
| Práctica / Inventario de bibliotecas | Retirar interfaz y manejador; LibraryRetirementPlan y pruebas intactos. |
| Herramientas / Diagnóstico de temporales | Retirar interfaz y manejadores de diagnóstico/limpieza de cierres vacíos; RuntimeRecoveryInventory y pruebas intactos. |
| Herramientas / Restablecer preferencias y salir, Restaurar respaldo de preferencias y salir | Retirar flujos técnicos que requieren cerrar todas las instancias y operar sobre respaldos properties. Mantener ProfilePreferencesMaintenance y pruebas. Un futuro restablecimiento amigable requiere diseño de producto explícito. |
| Herramientas / Respaldar biblioteca o comandos, Restaurar biblioteca o comandos | Retirar flujo que pide identificar versiones, commands o .codetrace. Mantener ProfileDataArchive y pruebas. No sustituirlo por botón de borrado ni respaldo automático. |
| Archivo, Práctica, Ver, Herramientas, Ayuda | Conservar acciones de proyecto, biblioteca de práctica, modo lectura, búsqueda, preferencias, estructura, consola, concentración y ayuda. |
| Biblioteca modificada | Mantener decisión segura de abrir una copia nueva, sin detalles de propiedad/manifest ni rutas internas. Registrar excepción fuera de GUI. |
| Preferencias | Conservar configuración de fuentes, apariencia, sonidos, comandos y avisos. |
| Consola integrada y mapa de dependencias | Capacidades pedagógicas para programadores; no son andamio técnico del propio producto. |
| Acerca de / licencias, accesibilidad | Conservar información del producto y atribuciones. |
| Previsualización Markdown/WebP, medios | Conservar presentación y degradación funcional. Mensajes sobre FFmpeg se mantienen cuando el usuario necesita un códec/conversión. |
## Alcance
Inspección estática de CodeTraceApp, PreferencesWindow, PracticeLibraryDialog, ProductDialogs, CommandSettingsPane, CommandConsolePane, ReferenceMediaPane, MarkdownPracticePane, ReadOnlyMarkdownPane y ManagedWebViews. No certifica todos los diálogos dinámicos ni todos los casos de error: queda aceptación visual real. No cambiar semántica de sesiones, sonidos, preferencias normales, archivos, instalación ni datos del usuario. No retirar clases de mantenimiento ni pruebas. El diálogo de inventario sobredimensionado desaparece del producto en lugar de rediseñarlo. Se mantienen mensajes de error accionables y confirmaciones que protegen archivos reales.
## Control de regresión
CodeTraceAppSmokeTest comprueba las acciones exactas de los cinco menús públicos en la escena JavaFX real y el submenú modalidad. Incorporar cambios futuros a la lista solo si se justifica su valor para el usuario. Los tests de servicios internos deben seguir aprobando. Revalidar los cuatro workflows del candidato exacto. No se publica release ni se reduce el alcance de desinstalación integral por esta corrección.
