# Referencias normativas pendientes de incorporación

Portal oficial: https://www.sri.gob.ec/facturacion-electronica

Línea base propuesta: ficha técnica off-line 2.34 (julio 2026), factura 2.1.0, nota de crédito 1.1.0; verificar los XSD, catálogos de códigos y servicios de certificación contra sus archivos oficiales antes de implementar. Revisar la resolución de proveedores de software NAC-DGERCGC26-00000027 y las disposiciones sobre transmisión y corrección.

No se han archivado todavía los documentos oficiales ni comprobado sus huellas. Las tasas DEMO_10 y DEMO_0 son ficticias, sin correspondencia tributaria afirmada. No usar estos ejemplos para facturación real.

## Verificación parcial del algoritmo (2026-12-04)
Ficha oficial v2.34, julio de 2026, páginas impresas 11–12, sección 5.2 y tablas 1–3:
https://www.sri.gob.ec/o/sri-portlet-biblioteca-alfresco-internet/descargar/f8d9bb36-5632-4f96-b463-b9265b55338c/FICHA%20TE%CC%81CNICA%20COMPROBANTES%20ELECTRO%CC%81NICOS%20ESQUEMA%20OFFLINE%20Versio%CC%81n%202.34.pdf
Se comprobó la estructura de 48 dígitos más verificador y los factores cíclicos de 2 a 7. El ejemplo 41261533 da 6. ClaveAcceso.java implementa solo estructura para certificación, no comprueba habilitación ni firma. El documento original no se ha incorporado ni verificado por SHA-256. El XSD factura-demo.xsd es propio y no debe confundirse con factura 2.1.0 oficial.

## Archivos oficiales localizados el 2026-12-04
Portal: https://www.sri.gob.ec/facturacion-electronica (Información técnica y guías).
- Factura: versiones 1.0.0, 1.1.0, 2.0.0 y 2.1.0, paquete actualizado en febrero de 2022. URL: https://www.sri.gob.ec/o/sri-portlet-biblioteca-alfresco-internet/descargar/05546998-6f29-4870-be3b-62650f312a6c/XML%20y%20XSD%20Factura.zip
- Nota de crédito: versiones 1.0.0 y 1.1.0, paquete actualizado en febrero de 2022. URL: https://www.sri.gob.ec/o/sri-portlet-biblioteca-alfresco-internet/descargar/dfc944cd-5f18-4433-a626-3cc64cfc4549/XML%20y%20XSD%20Nota%20de%20Cr%C3%A9dito.zip

El portal lista estos paquetes; el acceso directo a sus bytes falló en el entorno de edición. descargar-esquemas.py y el flujo independiente sri-esquemas.yml intentan adquirir los originales y registrar SHA-256. No se declaran archivados, inspeccionados o validados hasta que exista evidencia verificable. Los originales no se distribuyen automáticamente dentro de CodeTrace.

## Adquisición confirmada
La ejecución 47445225203 adquirió ambos ZIP el 2026-12-04. Se descargó el artefacto 15899271705 y se recalcularon todos los SHA-256: coincidieron los dos ZIP y los doce archivos XML/XSD. HUELLAS_SRI.json congela los ZIP y los dos XSD elegidos. Los esquemas originales importan xmldsig-core-schema.xsd y no incluyen ese archivo; por tanto, no basta con abrir el ZIP. Se añade validación aislada con dependencia W3C (https://www.w3.org/TR/xmldsig-core1/, sección 9), sin alterar los XSD originales. El resultado de la nueva validación permanece pendiente. Los ejemplos oficiales contienen datos ilustrativos y no se deben transmitir.
