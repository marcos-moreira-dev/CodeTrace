# Cliente HTTP local — dominio

## Conceptos y flujo

Una integración entre sistemas utiliza un contrato de comunicación para solicitar información a otro proceso. Una aplicación puede actuar como servidor ante su cliente y, durante la misma petición, como cliente de un proveedor.

PartnerController recibe GET /partner-status; PartnerClient utiliza RestClient para pedir GET /status al socio local. LocalPartner es un ejecutable auxiliar independiente, no un bean necesario para compilar la aplicación. El proveedor devuelve texto READY; el controlador lo envuelve en un record Status que Spring serializa como JSON.

El ejercicio limita el destino a localhost por diseño y establece timeouts de conexión y lectura de tres segundos cada uno. Los fallos RestClientException se traducen a 502. No implementa autenticación, reintentos ni comunicación real con terceros. Las pruebas crean su propio proveedor temporal, sin utilizar el proceso manual.

## Siguiente paso

Abre BUILD_ORDER.md en la misma carpeta del árbol de CodeTrace para elegir un recorrido de construcción.
