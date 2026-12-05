# Integración normativa por etapas

1. Lee FUENTES.md y ACTUALIZACION_NORMATIVA.md.
2. descarga-esquemas (descargar-esquemas.py): adquirir los ZIP oficiales sin enviarlos al SRI. Se crea originales/ con manifiesto. Si ya existe, preservar esa copia y trabajar con otra carpeta, no sobrescribir silenciosamente.
3. Revisar la estructura real y elegir factura 2.1.0 y nota de crédito 1.1.0. Identificar las dependencias de esquemas. Registrar correspondencia campo por campo y comprobar licencia de redistribución.
4. Construir generador oficial aislado de XmlDemo. Primero validar ejemplos; después construir documentos con los campos y códigos reales.
5. Verificar XAdES-BES conforme a la ficha y usar certificados de prueba. La firma de un documento no acredita su autorización.
6. Solo tras completar los pasos anteriores, implementar un adaptador de certificación con endpoint fijo, timeouts y consulta antes de reintentar. No activar producción.

El flujo de adquisición no es parte del arranque del facturador ni de la ejecución offline. Nunca utilizar los datos ficticios para transmitir al SRI.

## Laboratorio estructural
MuestraXmlSri.java escribe dos documentos ficticios, sin conexión con la base de datos. Utiliza la estructura observada en los XSD originales y ClaveAcceso. No los usa para emitir facturas. validar-esquemas.py verifica SHA-256, resuelve exclusivamente el XSD XMLDSig y comprueba casos positivos y negativos. La huella SHA-256 de la dependencia W3C ya está congelada en el validador. No se redistribuye junto a las referencias; la revisión de licencia continúa pendiente. La validez XSD no implica que las identificaciones, tasas, datos tributarios, firma o autorización sean válidos. Los ejemplos oficiales se informan por separado, no se alteran.

## Firma de estudio
Consulta FIRMA_LAB.md. Las muestras firmadas utilizan las tres referencias del perfil estudiado y SHA-256; no son un certificado de interoperabilidad SRI.

## Contrato SOAP
Consulta SOAP_LAB.md. Implementa y prueba primero el códec independiente, sin cliente de red. No unirlo al emisor local hasta validar interoperabilidad y política de firma.
