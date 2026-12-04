# Facturador electrónico — Ecuador

Proyecto integral de CodeTrace 0.6.0. Empresa ficticia Delta Informática: vende periféricos y presta mantenimiento. El objetivo es entender el dominio y reconstruir el sistema, no memorizar una arquitectura.

## Inicio
Lee 00-dominio/DOMINIO.md, DECISIONES_CONGELADAS.md y REGLAS_DE_NEGOCIO.md antes de abrir código. BUILD_ORDER.md explica el orden de construcción. La carpeta 01-postgresql contiene el esquema inicial; 02-spring-boot contiene el núcleo monetario Java independiente de HTTP y de la base de datos.

## Estado de esta entrega
Esqueleto de dominio, 16 tablas y núcleo monetario con pruebas. La API REST permite consultar el catálogo, calcular una vista previa y persistir borradores. La primera pantalla Angular permite preparar y recuperar borradores usando la API local. No hay todavía autenticación, API de emisión, firma, RIDE ni transmisión al SRI. No emite comprobantes fiscales. Las tarifas de semilla son exclusivamente simuladas. La futura categoría independiente de CodeTrace se incorporará después de las pruebas integrales.

## Seguridad
No introducir RUC reales, certificados, contraseñas ni datos personales. No transmitir los datos de ejemplo al SRI.
