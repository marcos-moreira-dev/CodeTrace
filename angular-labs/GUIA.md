# Angular 22 — arquetipos de productos web

Colección de 16 arquetipos independientes. Cada proyecto es independiente: fuentes principales en la raíz, recursos locales, configuración, BUILD_ORDER.md, DISENO.md y pruebas. Angular 22.3.0, TypeScript 6.0.3 y Node 24.15+. No se requiere backend.

## Primera entrega

[01 — Landing Almendra](01-landing/BUILD_ORDER.md): hero dividido, centrado y de servicios. CSS nativo, menú móvil, señales y control de flujo.

[02 — Login Nexo](02-login/BUILD_ORDER.md): acceso simulado y formularios reactivos.

[15 — Portafolio Meridiano](15-portafolio/BUILD_ORDER.md): galería filtrable y variante editorial.

[16 — Configuración Nexo](16-configuracion/BUILD_ORDER.md): preferencias y persistencia local.

[03 — Catálogo Roble](03-catalogo/BUILD_ORDER.md): filtros, tarjetas y ficha.

[04 — Dashboard Horizonte](04-dashboard/BUILD_ORDER.md): rutas y panel operativo.

[11 — Maestro-detalle](11-maestro-detalle/BUILD_ORDER.md): comunicación padre-hijo.

[13 — Reportes Delta](13-reportes/BUILD_ORDER.md): filtros, gráfico y CSV.

[05 — CRUD Roble](05-crud/BUILD_ORDER.md): servicio y formularios.

[06 — Cotizador Motor Norte](06-cotizador/BUILD_ORDER.md): FormArray y totales.

[07 — Agenda Clara](07-agenda/BUILD_ORDER.md): horarios, colisiones y reservas simuladas.

[14 — Configurador Vector](14-configurador/BUILD_ORDER.md): compatibilidad y estado derivado.

[08 — Carrito Almendra](08-carrito/BUILD_ORDER.md): pedido y estado compartido.

[09 — POS Grano](09-pos/BUILD_ORDER.md): venta de mostrador y ticket.

[10 — Kanban Mesa Técnica](10-kanban/BUILD_ORDER.md): drag/drop y botones alternativos.

[12 — Portal Mesa Técnica](12-portal/BUILD_ORDER.md): HTTP local, rutas y estados.

Los 16 arquetipos tienen implementación inicial. Los 16 proyectos aprobaron en la ejecución 47399745798; esta colección incorpora 48 capturas originales y 16 lockfiles. Abre capturas/README.md dentro de cada proyecto para consultarlas. Las pruebas y capturas nuevas se verifican por proyecto. No confundir código implementado con código validado ni capturas pendientes con capturas reales. La colección Angular aparece separada en el selector de CodeTrace 0.5.0. Los archivos HTML y CSS se pueden practicar en esta colección, igual que TypeScript. DISENO.md y BUILD_ORDER.md se consultan sin mecanografiarlos.

## Criterio editorial

Complejidad justa, explicaciones de Angular vinculadas al dominio, HTML semántico y CSS comentado por intención. Las guías explican cómo construir desde cero; no son un índice. No se distribuyen node_modules ni dependencias descargadas. Primera instalación en una copia con Internet, después ejecución local.

## Contexto antes del código

Cada proyecto incluye DOMINIO.md: qué problema resuelve, conceptos, flujo, reglas y resultado auténtico. Empieza por ese documento; después consulta DISENO.md y BUILD_ORDER.md.

- [Página de presentación comercial](01-landing/DOMINIO.md)
- [Acceso e identidad](02-login/DOMINIO.md)
- [Catálogo comercial](03-catalogo/DOMINIO.md)
- [Panel de control operativo](04-dashboard/DOMINIO.md)
- [Administración de datos maestros](05-crud/DOMINIO.md)
- [Cotización comercial](06-cotizador/DOMINIO.md)
- [Agenda y reservas](07-agenda/DOMINIO.md)
- [Carrito de compra](08-carrito/DOMINIO.md)
- [Punto de venta](09-pos/DOMINIO.md)
- [Tablero de trabajo](10-kanban/DOMINIO.md)
- [Orden de trabajo y detalle](11-maestro-detalle/DOMINIO.md)
- [Portal de seguimiento de servicio](12-portal/DOMINIO.md)
- [Reportes administrativos](13-reportes/DOMINIO.md)
- [Configuración de productos compatibles](14-configurador/DOMINIO.md)
- [Portafolio profesional](15-portafolio/DOMINIO.md)
- [Preferencias de una aplicación](16-configuracion/DOMINIO.md)
