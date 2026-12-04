# Referencias normativas pendientes de incorporación

Portal oficial: https://www.sri.gob.ec/facturacion-electronica

Línea base propuesta: ficha técnica off-line 2.34 (julio 2026), factura 2.1.0, nota de crédito 1.1.0; verificar los XSD, catálogos de códigos y servicios de certificación contra sus archivos oficiales antes de implementar. Revisar la resolución de proveedores de software NAC-DGERCGC26-00000027 y las disposiciones sobre transmisión y corrección.

No se han archivado todavía los documentos oficiales ni comprobado sus huellas. Las tasas DEMO_10 y DEMO_0 son ficticias, sin correspondencia tributaria afirmada. No usar estos ejemplos para facturación real.

## Verificación parcial del algoritmo (2026-12-04)
Ficha oficial v2.34, julio de 2026, páginas impresas 11–12, sección 5.2 y tablas 1–3:
https://www.sri.gob.ec/o/sri-portlet-biblioteca-alfresco-internet/descargar/f8d9bb36-5632-4f96-b463-b9265b55338c/FICHA%20TE%CC%81CNICA%20COMPROBANTES%20ELECTRO%CC%81NICOS%20ESQUEMA%20OFFLINE%20Versio%CC%81n%202.34.pdf
Se comprobó la estructura de 48 dígitos más verificador y los factores cíclicos de 2 a 7. El ejemplo 41261533 da 6. ClaveAcceso.java implementa solo estructura para certificación, no comprueba habilitación ni firma. El documento original no se ha incorporado ni verificado por SHA-256. El XSD factura-demo.xsd es propio y no debe confundirse con factura 2.1.0 oficial.
