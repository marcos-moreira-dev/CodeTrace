# Integración normativa por etapas

1. Lee FUENTES.md y ACTUALIZACION_NORMATIVA.md.
2. descarga-esquemas (descargar-esquemas.py): adquirir los ZIP oficiales sin enviarlos al SRI. Se crea originales/ con manifiesto. Si ya existe, preservar esa copia y trabajar con otra carpeta, no sobrescribir silenciosamente.
3. Revisar la estructura real y elegir factura 2.1.0 y nota de crédito 1.1.0. Identificar las dependencias de esquemas. Registrar correspondencia campo por campo y comprobar licencia de redistribución.
4. Construir generador oficial aislado de XmlDemo. Primero validar ejemplos; después construir documentos con los campos y códigos reales.
5. Verificar XAdES-BES conforme a la ficha y usar certificados de prueba. La firma de un documento no acredita su autorización.
6. Solo tras completar los pasos anteriores, implementar un adaptador de certificación con endpoint fijo, timeouts y consulta antes de reintentar. No activar producción.

El flujo de adquisición no es parte del arranque del facturador ni de la ejecución offline. Nunca utilizar los datos ficticios para transmitir al SRI.
