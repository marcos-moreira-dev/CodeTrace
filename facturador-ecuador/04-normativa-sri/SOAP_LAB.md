# Recepción y autorización: dos operaciones SOAP

Referencia: ficha SRI 2.34, sección 7.2–7.5, pp. 17–20. El contrato de recepción recibe bytes de XML firmado (base64 en SOAP); la consulta de autorización recibe la clave de acceso. RECIBIDA significa que se recibió el documento, no que esté autorizado. Consultar posteriormente con una demora configurable. El ejercicio no utiliza lotes.

WSDL de certificación documentados (solo referencia; no los invoca el código):
- https://celcer.sri.gob.ec/comprobantes-electronicos-ws/RecepcionComprobantesOffline?wsdl
- https://celcer.sri.gob.ec/comprobantes-electronicos-ws/AutorizacionComprobantesOffline?wsdl

Orden: estudia SoapSriLaboratorio.java (sobre SOAP 1.1, codificación Base64, nombres de operaciones, estados, mensajes y correlación de clave). PruebaSoapLaboratorio.java usa respuestas sintéticas en memoria, nunca un servidor externo. El perfil solo acepta una autorización, ambiente PRUEBAS y clave coincidente; rechaza Fault, campos duplicados, discrepancias y producción. Si no hay autorización, devuelve PENDIENTE; un estado desconocido queda INCIERTA. El XML retornado se conserva como texto. No se valida su firma ni cadena de confianza en este decodificador.

Una recepción DEVUELTA debe conducir a revisión; según numeral 5.10 la corrección de inconsistencias usa la misma clave y secuencial. Una autorización no exitosa no debe generar automáticamente otra factura. El servicio real necesitará transporte HTTPS, timeouts, límites de cuerpo, autenticidad TLS, persistencia de respuestas, política de recuperación y pruebas de interoperabilidad WSDL. No se implementa cliente de red real aquí.
