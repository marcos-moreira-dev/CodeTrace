# Angular 0.5.0 — alcance y seguimiento

Rama separada de la candidata 0.4.0, sin merge. Versión Maven 0.5.0-SNAPSHOT.

1. Landing (pastelería): piloto compilado y probado en Chromium; tres capturas reales en el artefacto 15863014221.
2. Login (empresa): implementado, QA pendiente.
3. Catálogo (ferretería): implementado; QA pendiente.
4. Dashboard (óptica): implementado; QA pendiente.
5. CRUD de clientes (ferretería): implementado; QA pendiente.
6. Cotizador (mecánica): implementado; QA pendiente.
7. Agenda (consultorio): implementado; QA pendiente.
8. Carrito (pastelería): implementado; QA pendiente.
9. POS (cafetería): implementado; QA pendiente.
10. Kanban (servicio técnico): implementado; QA pendiente.
11. Maestro-detalle (óptica): implementado; QA pendiente.
12. Portal (reparaciones): implementado; QA pendiente.
13. Reportes (distribuidora): implementado; QA pendiente.
14. Configurador (informática): implementado; QA pendiente.
15. Portafolio (software): implementado, QA pendiente.
16. Configuración (administración): implementado, QA pendiente.

Criterios: proyecto autónomo, CSS nativo, código proporcional, comentarios tecnológicos en contexto, guías de construcción/diseño, capturas reales de escritorio y móvil, comprobación a 768 px y sin dependencias remotas en runtime. El piloto usa ilustraciones SVG originales, no fotografías generadas ni capturas ficticias. Se fijan dependencias directas; se generará el lockfile mediante npm y se comprobará antes de consolidar la infraestructura. Integración offline y práctica de HTML/CSS implementadas en la rama Angular con caché v19; no se modifica v18.

Tanda anterior: landing, portafolio y configuración aprobaron Chromium; Verify aprobó Linux y Windows. Login falló en recuperación al no enlazar ngSubmit a un FormGroup; se corrige y se conserva la prueba original. Se incorporan cuatro proyectos nuevos en esta tanda.

Tanda de formularios: se agregan CRUD en memoria con servicio inyectable, cotizador con FormArray, agenda de semana fija y configurador con compatibilidad simplificada. El editor CRUD centrado es una sección en el flujo, no un diálogo modal; no se afirma haber implementado un modal accesible. No hay datos reales, cobros ni reservas externas.

Tanda operativa: carrito con servicio, POS táctil, Kanban con arrastre y botones, portal con HttpClient a JSON local, ruta parametrizada y recuperación de error. Los dieciséis proyectos están escritos; la compilación, pruebas y capturas se verifican antes de considerarlos terminados. No hay pagos, usuarios ni operaciones reales.

Matriz 47388530479: 15/16 proyectos aprobados; únicamente login falló en recuperación. Se simplifica esa recuperación mediante validación HTML nativa y se comprueba el caso inválido además del válido. Se añade la colección Angular al selector (18 entradas), con un marcador local que habilita la práctica de HTML/CSS solo en esa colección. DISENO.md y ORIGEN.md son material de consulta. Las capturas y lockfiles siguen pendientes de incorporar. Se requiere regresión de la nueva integración.

Se incorpora prueba de interfaz JavaFX real para abrir app.html, app.css y app.ts como TypingEditor y DISENO.md como consulta. La matriz Angular produce una colección consolidada solo si aprueban los dieciséis trabajos; el script valida dimensiones PNG y coincidencia de lockfiles, conserva bytes originales y registra SHA-256. El artefacto consolidado es de revisión y no escribe automáticamente en GitHub.

El empaquetado Windows de la rama Angular depende del artefacto consolidado y no se ejecuta si la matriz falla. El JAR del portable deberá contener cada ruta del catálogo, 16 lockfiles y las capturas reales con SHA-256 coincidente. Se produce un candidato, no una release ni un cambio de main. Los recursos gráficos actuales son SVG originales y no fotos generadas. La revisión visual y editorial integral sigue siendo un requisito.

Matriz 47395596974: 16/16 proyectos y consolidación aprobados. Maven 296 pruebas, 0 fallos, 7 omitidas. El empaquetado construyó el EXE pero falló el verificador por inserción duplicada en PowerShell; se reconstruye desde la versión previa intacta. La prueba gráfica Angular alcanzó sus aserciones pero cerró JavaFX dentro de startup y abortó el proceso; se difiere al event loop y se cancela el trabajo de fondo antes de salir. Se conserva el gate de evidencias y se repiten verificaciones.

Revisión visual de las 48 capturas consolidadas de la ejecución 47395596974: las huellas de los 48 PNG, 16 lockfiles y las 384 rutas del catálogo fueron comprobadas. Se observó recorte vertical en algunas capturas móviles y un reporte con tabla sin pintar. Se estabiliza layout/paint antes de cada captura, se verifica la altura del PNG contra la altura del documento, y se espera la tabla restaurada. La revisión de la nueva evidencia sigue pendiente.
