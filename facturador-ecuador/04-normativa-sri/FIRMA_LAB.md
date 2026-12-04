# Firma electrónica: laboratorio aislado

Referencia: ficha técnica SRI 2.34, secciones 6.1–6.8, páginas 15–16. Exige XAdES-BES 1.3.2, UTF-8, firma enveloped, cobertura del comprobante, propiedades firmadas y KeyInfo con certificado. Especifica RSA-SHA1 y PKCS12. El ejercicio usa RSA-SHA256 y digest SHA-256: diferencia intencional por seguridad; no se declara compatible con la recepción SRI. No se desactiva secureValidation para usar SHA-1.

Orden de reconstrucción:
1. MuestraXmlSri y ClaveAcceso: construir XML estructural ficticio.
2. keytool: generar certificado autofirmado RSA de 2048 bits en un PKCS12 temporal, alias laboratorio y DN CN=CodeTrace LAB NO VALIDO.
3. FirmaLaboratorio: cargar la clave y el certificado; crear tres referencias firmadas y propiedades XAdES de estudio; serializar sin reindentar.
4. Verificar con la clave pública esperada (no confiar automáticamente en el certificado embebido). Rechazar IDs duplicados, referencias externas y DTD.
5. PruebaFirmaLaboratorio: firmar las dos muestras y alterar contenido, propiedades, KeyInfo e identificadores.
6. Validar el XML firmado contra el XSD oficial; eso no valida por sí solo la política XAdES completa, cadena de confianza, revocación ni aceptación SRI.

El workflow crea el certificado fuera del repositorio y lo elimina al salir. Los XML de salida contienen únicamente el certificado público y datos ficticios. No cargar un .p12 real, ni habilitar una API de firma. La firma protege integridad; la autorización es otra operación. Un producto comercial requerirá revisión criptográfica, interoperabilidad con el perfil exigido por SRI y verificación de identidad y vigencia.

Documentación: https://docs.oracle.com/en/java/javase/22/security/java-xml-digital-signature-api-overview-and-tutorial.html
