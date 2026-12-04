# Angular 0.5.0 — alcance y seguimiento

Rama separada de la candidata 0.4.0, sin merge ni cambio de la versión Maven todavía.

1. Landing (pastelería): piloto compilado y probado en Chromium; tres capturas reales en el artefacto 15863014221.
2. Login (empresa): implementado, QA pendiente.
3. Catálogo (ferretería)
4. Dashboard (óptica)
5. CRUD de clientes (ferretería)
6. Cotizador (mecánica)
7. Agenda (consultorio)
8. Carrito (pastelería)
9. POS (cafetería)
10. Kanban (servicio técnico)
11. Maestro-detalle (óptica)
12. Portal (reparaciones)
13. Reportes (distribuidora)
14. Configurador (informática)
15. Portafolio (software): implementado, QA pendiente.
16. Configuración (administración): implementado, QA pendiente.

Criterios: proyecto autónomo, CSS nativo, código proporcional, comentarios tecnológicos en contexto, guías de construcción/diseño, capturas reales de escritorio y móvil, comprobación a 768 px y sin dependencias remotas en runtime. El piloto usa ilustraciones SVG originales, no fotografías generadas ni capturas ficticias. Se fijan dependencias directas; se generará el lockfile mediante npm y se comprobará antes de consolidar la infraestructura. Integración offline y práctica de HTML/CSS pendientes, no se modifica el catálogo v18 de 0.4.0.
