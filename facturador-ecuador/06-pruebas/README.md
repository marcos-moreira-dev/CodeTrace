# Qué demuestra cada prueba

El flujo .github/workflows/facturador.yml del repositorio es la receta canónica de la regresión integral. Crea una base desechable y verifica los resultados SQL intermedios. No se deben ejecutar los scripts de este directorio en orden alfabético ni contra datos existentes. Las pruebas emplean dos cuentas demo y la API local.

| Script o grupo | Invariante |
|---|---|
| api-seguridad.py | Anónimo, roles, CSRF y cierre de sesión |
| api-preview.py | El cálculo del servidor no escribe facturas |
| api-borradores.py | Versionado y conflicto de edición |
| carga-local.py | Carga pequeña de vistas previas, sin escrituras |
| Angular: pruebas iniciales | Borradores y catálogos en navegador real |
| api-emision.py | Secuencial, transacción, idempotencia |
| api-catalogos.py | Precios e identidad históricos |
| Angular emision-ui | Confirmación y consulta de factura |
| api-simulador.py + simulador-ui | Recepción persistida, pérdida de respuesta, recuperación |
| api-cobros.py + cobros-ui | Saldo, sobrepago simultáneo y monitor |
| api-correcciones.py | Corrección total sin pagos, permisos y duplicados |
| api-pdf.py | Descarga PDF desde el servidor |
| api-configuracion.py + configuracion-ui | Edición restringida, roles e instantáneas |

El orden de esta tabla reproduce los grupos del flujo CI. Las verificaciones SQL del workflow son parte de la prueba. Para reproducirlo manualmente utiliza una instancia y usuarios desechables, conserva las variables FACTURADOR_ADMIN_PASSWORD y FACTURADOR_OPERADOR_PASSWORD en la terminal de pruebas, instala dependencias con npm ci y el navegador con npx playwright install chromium.

Las pruebas de carga no establecen una capacidad de producción. No se ejecutan contra Render ni contra SRI. No se incluye un benchmark k6 en esta versión: carga-local.py es el mínimo aprobado sin dependencias externas de Python. Si amplías el producto, evalúa k6 y luego mide separadamente una infraestructura de staging autorizada.

Para entender las evidencias de XML, firma y SOAP consulta ../04-normativa-sri/BUILD_ORDER.md. El laboratorio normativo es independiente de los datos del facturador.
