# Angular 0.5.0 — alcance y seguimiento

Rama separada de la candidata 0.4.0, sin merge ni cambio de la versión Maven todavía.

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

Criterios: proyecto autónomo, CSS nativo, código proporcional, comentarios tecnológicos en contexto, guías de construcción/diseño, capturas reales de escritorio y móvil, comprobación a 768 px y sin dependencias remotas en runtime. El piloto usa ilustraciones SVG originales, no fotografías generadas ni capturas ficticias. Se fijan dependencias directas; se generará el lockfile mediante npm y se comprobará antes de consolidar la infraestructura. Integración offline y práctica de HTML/CSS pendientes, no se modifica el catálogo v18 de 0.4.0.

Tanda anterior: landing, portafolio y configuración aprobaron Chromium; Verify aprobó Linux y Windows. Login falló en recuperación al no enlazar ngSubmit a un FormGroup; se corrige y se conserva la prueba original. Se incorporan cuatro proyectos nuevos en esta tanda.

Tanda de formularios: se agregan CRUD en memoria con servicio inyectable, cotizador con FormArray, agenda de semana fija y configurador con compatibilidad simplificada. El editor CRUD centrado es una sección en el flujo, no un diálogo modal; no se afirma haber implementado un modal accesible. No hay datos reales, cobros ni reservas externas.

Tanda operativa: carrito con servicio, POS táctil, Kanban con arrastre y botones, portal con HttpClient a JSON local, ruta parametrizada y recuperación de error. Los dieciséis proyectos están escritos; la compilación, pruebas y capturas se verifican antes de considerarlos terminados. No hay pagos, usuarios ni operaciones reales.
