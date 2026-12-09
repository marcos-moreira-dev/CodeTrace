# Facturador electrónico — Ecuador

Proyecto integral de CodeTrace 0.6.0, con Delta Informática como empresa ficticia. Aprende a reconstruir una aplicación completa desde sus reglas de negocio. Abre primero 00-dominio/DOMINIO.md y consulta el glosario, los casos de uso y las reglas pertinentes; después elige un recorrido en BUILD_ORDER.md antes del código.

## Mira primero el resultado

Abre [RESULTADOS.md](RESULTADOS.md): galería de las ocho pantallas reales, estados de emisión, cobros y laboratorio. Las imágenes originales también están en `03-angular/capturas/`; los diagramas explican la arquitectura, no sustituyen las pantallas.

![Factura en ejecución](03-angular/capturas/escritorio.png)

## Mapa del proyecto

| Carpeta | Responsabilidad |
|---|---|
| 00-dominio | Actores, invariantes, glosario, decisiones y casos de uso |
| 01-postgresql | 17 tablas, restricciones, consultas y migraciones |
| 02-spring-boot | Núcleo monetario, API, sesiones, emisión, cobros, corrección y PDF |
| 03-angular | Ocho pantallas, HTTP, formularios y estados |
| 04-normativa-sri | Fuentes, laboratorio de XML/XSD, firma y SOAP |
| 05-diagramas | Contexto y arquitectura |
| 06-pruebas | Pruebas HTTP, concurrencia y carga |
 
## Qué puedes hacer

Consultar todas las guías, reconstruir SQL, Java, TypeScript, HTML, CSS y Python en CodeTrace. Para ejecutar el sistema necesitas copiar el proyecto fuera de la biblioteca y preparar Java 21, Maven, PostgreSQL 18 y Node 24. No se empaquetan dependencias de terceros ni bases activas.

El facturador administra exclusivamente datos ficticios. XML oficial de muestra, firma RSA-SHA256 autofirmada y contrato SOAP son laboratorios aislados. No hay firma fiscal, RIDE oficial, cliente de red tributario ni transmisión a certificación o producción. El PDF de práctica no tiene validez tributaria.

El último sistema administrativo y los laboratorios aprobados corresponden al commit 34f8350f9a319b71cdacb960cff7fecb402e7d51. Consulta ESTADO.md para el historial. Las pruebas del paquete CodeTrace se ejecutan por separado.

## Ejecutar una copia

Consulta [EJECUCION.md](EJECUCION.md) para la preparación en Windows y el recorrido manual; [06-pruebas/README.md](06-pruebas/README.md) explica qué demuestra la batería integral.

Aplica los siete SQL de 01-postgresql por orden en una base de práctica vacía. Configura FACTURADOR_DB_URL, FACTURADOR_DB_USER, FACTURADOR_DB_PASSWORD y FACTURADOR_ADMIN_PASSWORD / FACTURADOR_OPERADOR_PASSWORD (claves ficticias de 12 caracteres o más). Ejecuta Maven en 02-spring-boot y npm ci (lockfile incluido), seguido de npm start en 03-angular. El servidor escucha solo en loopback. No introduzcas datos ni certificados reales.
