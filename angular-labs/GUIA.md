# Angular 22 — arquetipos de productos web

Colección en desarrollo para CodeTrace 0.5.0. Cada proyecto es independiente: fuentes principales en la raíz, recursos locales, configuración, BUILD_ORDER.md, DISENO.md y pruebas. Angular 22.3.0, TypeScript 6.0.3 y Node 24.15+. No se requiere backend.

## Primera entrega

[01 — Landing Almendra](01-landing/BUILD_ORDER.md): hero dividido, centrado y de servicios. CSS nativo, menú móvil, señales y control de flujo.

[02 — Login Nexo](02-login/BUILD_ORDER.md): acceso simulado y formularios reactivos.

[15 — Portafolio Meridiano](15-portafolio/BUILD_ORDER.md): galería filtrable y variante editorial.

[16 — Configuración Nexo](16-configuracion/BUILD_ORDER.md): preferencias y persistencia local.

[03 — Catálogo Roble](03-catalogo/BUILD_ORDER.md): filtros, tarjetas y ficha.

[04 — Dashboard Horizonte](04-dashboard/BUILD_ORDER.md): rutas y panel operativo.

[11 — Maestro-detalle](11-maestro-detalle/BUILD_ORDER.md): comunicación padre-hijo.

[13 — Reportes Delta](13-reportes/BUILD_ORDER.md): filtros, gráfico y CSV.

Quedan ocho arquetipos. Las pruebas y capturas nuevas se verifican por proyecto. No confundir código implementado con código validado ni capturas pendientes con capturas reales. La integración en el selector de CodeTrace se hará tras comprobar el piloto.

## Criterio editorial

Complejidad justa, explicaciones de Angular vinculadas al dominio, HTML semántico y CSS comentado por intención. Las guías explican cómo construir desde cero; no son un índice. No se distribuyen node_modules ni dependencias descargadas. Primera instalación en una copia con Internet, después ejecución local.
