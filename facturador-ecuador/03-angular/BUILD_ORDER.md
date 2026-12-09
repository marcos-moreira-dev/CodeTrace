# Reconstrucción Angular — cortes verticales

## Preparación de la versión distribuida

Copia package.json, package-lock.json, angular.json, tsconfig.json, proxy.conf.json, playwright.config.ts y vitest.config.ts como configuración. Los archivos se encuentran en la raíz del módulo; conserva sus rutas. npm ci usa el archivo de bloqueo para resolver dependencias. Ejecuta el backend local con el esquema y las cuentas de práctica preparados según EJECUCION.md.

## Bottom-up — reconstrucción actual

### Contratos y servicios

1. `modelos.ts`
2. `sesion.service.ts`
3. `facturacion.service.ts`
4. `catalogos.service.ts`

### Paneles de hojas

1. `clientes-panel.ts`
2. `clientes-panel.html`
3. `productos-panel.ts`
4. `productos-panel.html`
5. `catalogos.css`
6. `simulador-panel.ts`
7. `simulador-panel.html`
8. `simulador-panel.css`
9. `cobros-panel.ts`
10. `cobros-panel.html`
11. `cobros-panel.css`
12. `correccion-panel.ts`
13. `correccion-panel.html`
14. `monitor-panel.ts`
15. `monitor-panel.html`
16. `monitor-panel.css`
17. `configuracion-panel.ts`
18. `configuracion-panel.html`
19. `configuracion-panel.css`

### Historial y composición

1. `historial-panel.ts`
2. `historial-panel.html`
3. `historial-panel.css`
4. `app.ts`
5. `app.html`
6. `app.css`
7. `sesion-app.ts`
8. `sesion-app.html`
9. `sesion-app.css`

### Arranque y estilo global

1. `styles.css`
2. `index.html`
3. `main.ts`

correccion-panel.ts reutiliza cobros-panel.css; no existe una hoja correccion-panel.css independiente. Los paneles se componen en el historial y en App; SesionApp contiene el acceso y App. main.ts arranca SesionApp y registra el interceptor HTTP.

## Top-down — reconstrucción actual

1. `index.html` — bosquejar el punto de montaje.
2. `main.ts` — bosquejar arranque de SesionApp y registro del interceptor.
3. `sesion-app.html` — bosquejar el acceso y el área de trabajo.
4. `sesion-app.ts` — deducir identidad, login y composición de App.
5. `app.html` — bosquejar factura, navegación y acciones.
6. `app.ts` — deducir formulario, selección de módulos y datos requeridos.
7. `historial-panel.html` — bosquejar consulta de documento y operaciones asociadas.
8. `historial-panel.ts` — deducir los paneles de simulación, cobro y corrección.
9. `clientes-panel.html` y `productos-panel.html` — bosquejar gestión de maestros.
10. `simulador-panel.html`, `cobros-panel.html`, `correccion-panel.html`, `monitor-panel.html` y `configuracion-panel.html` — bosquejar contratos de pantalla.
11. `modelos.ts` — concretar los tipos que exigen los formularios y las respuestas.
12. `sesion.service.ts`, `facturacion.service.ts` y `catalogos.service.ts` — concretar comunicación y manejo de sesión.
13. Implementar cada archivo de componente y estilo enumerado en Bottom-up; completar primero los paneles de hojas y luego la composición.
14. Completar `main.ts` y verificar las rutas, plantillas y estilos.

Top-down comienza por responsabilidades y contratos; no supone que las plantillas incompletas se ejecuten. La lista Bottom-up identifica las fuentes reales que deben completarse. No hay cálculo fiscal autoritativo en Angular.

## Híbrido y comprobación de la versión actual

1. Verificar modelos y contratos.
2. Reconstruir el acceso y un corte vertical de catálogo y vista previa.
3. Incorporar borradores, emisión e historial.
4. Completar los paneles restantes, sin omitir seguridad ni CSRF.
5. Seguir EJECUCION.md para iniciar el sistema completo y 06-pruebas para las comprobaciones con backend real.

Las pruebas existentes bajo _pruebas son modelos.test.ts, app.spec.ts, seguridad.spec.ts, emision.spec.ts, simulador.spec.ts, cobros.spec.ts y configuracion.spec.ts. Las capturas son material de consulta, no fuentes a mecanografiar. La versión final contiene todas las funcionalidades descritas, no una serie de aplicaciones independientes.

## Historial didáctico de incorporación de responsabilidades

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
