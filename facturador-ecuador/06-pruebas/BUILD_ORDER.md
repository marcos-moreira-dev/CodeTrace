# Pruebas del primer corte

api-preview.py verifica precios resueltos por servidor, fechas, reglas monetarias y precisión decimal por JSON. api-borradores.py comprueba creación, edición y dos actualizaciones concurrentes: exactamente una debe ganar. carga-local.py prueba 40 lecturas con cinco trabajadores, mide p95 y peticiones por segundo y falla si una respuesta es incorrecta.

Ejecutar solo sobre datos ficticios y backend local preparado. La carga de CI no establece capacidad de producción; posteriormente se comprobará un despliegue controlado en Render. No envía solicitudes al SRI.
