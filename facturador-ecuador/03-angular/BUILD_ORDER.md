# Reconstrucción Angular — cortes verticales

La guía explica el orden didáctico. La aplicación distribuida contiene todas las etapas.

Este es el orden recomendado para escribir archivos, no su orden de ejecución.

1. modelos.ts: contrato con la API y validación superficial de entrada.
2. facturacion.service.ts: HttpClient y operaciones REST.
3. app.ts: FormArray, control de estados y respuestas.
4. app.html: controles, filas dinámicas y resumen.
5. styles.css y app.css: shell, grid y adaptación.
6. main.ts e index.html: arranque standalone.
7. package.json, angular.json, tsconfig.json, proxy.conf.json: configuración reproducible.
8. _pruebas: modelo de entrada y navegador contra backend real.

Para ejecutar el sistema completo, utiliza los siete SQL, inicia backend en 8080, configura usuarios demo y ejecuta npm ci seguido de npm start en esta carpeta. El proxy reenvía /api a localhost:8080. Consulta ../EJECUCION.md. En este primer corte conceptual se estudian borradores; la autenticación se añade en los pasos 18–20.

Reto: añade un selector de borradores existentes sin duplicar el motor de cálculo.

## Pantallas de catálogos
9. catalogos.service.ts: contratos de datos maestros y HTTP.
10. clientes-panel.ts y clientes-panel.html: registro de compradores ficticios.
11. productos-panel.ts y productos-panel.html: código, precio decimal y estado activo.
12. catalogos.css: composición compartida de tabla y editor.
13. app.ts y app.html: navegación por módulos; se preservan entradas de factura y se invalidan importes al volver.

Las bajas lógicas conservan referencias. Las pantallas se limitan a datos ficticios; los permisos ADMIN del backend se incorporan en los pasos 18–20. No desplegar fuera del equipo local.

## Emisión e historial
14. modelos.ts y facturacion.service.ts: contrato de emisión y consulta.
15. historial-panel.ts, HTML y CSS: consulta de datos históricos.
16. app.ts y app.html: confirmar borrador guardado y tratar resultado incierto.
17. _pruebas/emision.spec.ts: emisión y consulta real después de pruebas REST.

La UUID se conserva en memoria mientras permanece abierta la interfaz. No confundir un comprobante local con autorización fiscal. El listado se limita a 100 documentos.

## Acceso
18. sesion.service.ts: sesión, token CSRF y interceptor.
19. sesion-app.ts, HTML y CSS: formulario de acceso y composición del área de trabajo.
20. main.ts: registro del interceptor. El servidor decide permisos; ocultar botones no sustituye autorización.

Las contraseñas no se almacenan en Angular. El token CSRF se mantiene en memoria y se solicita otra vez tras login. No habilitar producción.

## Laboratorio tributario
21. simulador-panel.ts, HTML y CSS: consulta de tarea, escenario y procesamiento explícito. El servidor impide cambiar el escenario después del primer paso.
22. historial-panel.ts: refresca el documento tras procesar sin sustituir el resto de la vista.
23. simulador.spec.ts: pérdida de respuesta, recuperación y descarga de XML local.

Solo ADMIN puede operar este laboratorio. La selección de escenario existe para enseñar el dominio y desaparecería de una integración real.

## Cobros y monitor
24. cobros-panel.ts, HTML y CSS: consultar saldo y registrar dinero ficticio; conservar UUID de reintento en memoria.
25. monitor-panel.ts, HTML y CSS: agregados del servidor, filtro por fecha, barras proporcionales.
26. cobros.spec.ts: comprobar cobro parcial y consulta de otra fecha con sesión FACTURADOR.
Los indicadores se agrupan por fecha de la factura, no por fecha de recepción del pago. No equivalen a contabilidad.

## Configuración
27. configuracion-panel.ts, HTML y CSS: formulario de emisor ficticio, series y vigencias de solo lectura, ambiente bloqueado.
28. configuracion.spec.ts: edición y capturas completas.

## Corrección local y representación documental
29. correccion-panel.ts y correccion-panel.html: confirmación explícita, motivo, UUID y referencia histórica. Solo ADMIN puede corregir, y el backend rechaza facturas con pagos.
30. historial-panel.html: descarga PDF de práctica. No equivale a RIDE oficial.
31. capturas/README.md: comparar la interfaz reconstruida con las 20 capturas reales. No escribir las imágenes como código.
