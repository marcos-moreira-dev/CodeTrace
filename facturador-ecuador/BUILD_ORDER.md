# Cómo reconstruir el facturador integral

No empieces copiando la interfaz. Primero identifica la intención del usuario y las invariantes que deben cumplirse aunque falle el navegador o la red.

## Ruta híbrida recomendada
1. Lee 00-dominio/DOMINIO.md, GLOSARIO.md y CASOS_DE_USO.md. Distingue borrador, emisión, recepción, autorización, cobro y corrección.
2. Reconstruye 01-postgresql/BUILD_ORDER.md; prueba las restricciones con 04_pruebas.sql y aplica las migraciones.
3. En 02-spring-boot/BUILD_ORDER.md empieza con los records y CalculadoraFactura. Prueba BigDecimal y el redondeo.
4. Conecta catálogo, vista previa y borrador mediante JDBC. Reconstruye los contratos HTTP antes de Angular.
5. Añade emisión transaccional, historial y sesiones. Observa SELECT FOR UPDATE, UPDATE RETURNING y las instantáneas.
6. Reconstruye 03-angular/BUILD_ORDER.md: formularios, catálogos, confirmación, historial, roles, cobros, monitor y configuración.
7. Implementa el simulador, la corrección local y PDF. Compara los datos históricos con los maestros actuales.
8. Estudia 04-normativa-sri/BUILD_ORDER.md: algoritmo de clave, muestras XML, firma, SOAP. Estos laboratorios no se conectan al emisor comercial.
9. Ejecuta las pruebas de 06-pruebas en una copia preparada, y compara capturas de la interfaz cuando estén disponibles.

## Alternativas
Top-down: define pantallas y contratos, después baja a servicios, restricciones y pruebas. Bottom-up: esquema, cálculo, persistencia, API y finalmente UI. En ambos casos el cálculo autoritativo reside en Java.

## Criterio de cierre
Reconstruye cada corte vertical, ejecuta sus pruebas y explica qué regla de negocio protege cada transacción. El proyecto local es de simulación: no sustituye certificación ni legislación vigente.

## Repaso visual y comprobación
Consulta [05-diagramas/README.md](05-diagramas/README.md) para visualizar las relaciones, componentes, emisión y recuperación. Ejecuta una copia siguiendo EJECUCION.md y contrasta las invariantes con 06-pruebas/README.md. Los casos CU13 y CU18 completos, RIDE fiscal, transporte y certificación quedan fuera de este cierre didáctico.
