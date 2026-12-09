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

## Bottom-up — desde las reglas hacia la interfaz

1. `00-dominio/DOMINIO.md`, `GLOSARIO.md`, `CASOS_DE_USO.md` y `REGLAS_DE_NEGOCIO.md`: estudiar las invariantes.
2. `01-postgresql/BUILD_ORDER.md`: reconstruir los siete SQL en su secuencia de ejecución.
3. `02-spring-boot/BUILD_ORDER.md`: reconstruir los records monetarios y CalculadoraFactura; después persistencia, seguridad, servicios y controladores por cortes.
4. En el mismo módulo, incorporar emisión, simulador, cobros, corrección y PDF de práctica. Comprobar cada contrato.
5. `03-angular/BUILD_ORDER.md`: reconstruir modelos, servicios, componentes, plantillas, estilos y arranque.
6. `04-normativa-sri/BUILD_ORDER.md`: estudiar los laboratorios independientes sin conectarlos a la emisión.
7. `06-pruebas/BUILD_ORDER.md` y `06-pruebas/README.md`: verificar el sistema preparado siguiendo EJECUCION.md.

## Top-down — desde las necesidades del usuario

1. `00-dominio/CASOS_DE_USO.md`: elegir el recorrido que debe poder realizar el operador.
2. `03-angular/DISENO.md` y `03-angular/BUILD_ORDER.md`: bosquejar pantallas, acciones y respuestas; identificar los contratos en modelos.ts y los servicios HTTP.
3. `02-spring-boot/BUILD_ORDER.md`: bosquejar controladores y contratos; derivar servicios, reglas, cálculo y operaciones de persistencia.
4. `01-postgresql/BUILD_ORDER.md`: definir las restricciones, claves y relaciones necesarias.
5. Completar y ejecutar el esquema, los datos y las migraciones; implementar el backend, después conectar las pantallas reales.
6. Completar la seguridad, emisión y módulos restantes por cortes coherentes, con sus pruebas.
7. Estudiar separadamente `04-normativa-sri/BUILD_ORDER.md` y ejecutar la regresión de `06-pruebas`.

Los bosquejos top-down pueden no compilar o ejecutar hasta completar sus dependencias. No cambian el orden de ejecución de las migraciones. El cálculo autoritativo reside siempre en Java.

Las guías de los módulos contienen los archivos específicos. Sus cortes históricos muestran cómo se introdujeron las responsabilidades, no versiones separadas de la aplicación distribuida.

## Criterio de cierre
Reconstruye cada corte vertical, ejecuta sus pruebas y explica qué regla de negocio protege cada transacción. El proyecto local es de simulación: no sustituye certificación ni legislación vigente.

## Repaso visual y comprobación
Consulta [05-diagramas/README.md](05-diagramas/README.md) para visualizar las relaciones, componentes, emisión y recuperación. Ejecuta una copia siguiendo EJECUCION.md y contrasta las invariantes con 06-pruebas/README.md. Los casos CU13 y CU18 completos, RIDE fiscal, transporte y certificación quedan fuera de este cierre didáctico.
