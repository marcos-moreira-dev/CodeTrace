# Estado de implementación

Tanda 1: dominio, decisiones, 16 tablas PostgreSQL, datos de simulación, consultas y pruebas SQL, núcleo de cálculo Java con siete pruebas unitarias escritas, diagrama de contexto. CI configurado. Pendientes resultados de ejecución.

El código aún no implementa la emisión, persistencia Java, autenticación, Angular, PDF, firma, ni SRI. No se modifican la biblioteca, la versión Maven raíz, ni la rama Angular 0.5.0.

Tanda 2: API REST de solo lectura y vista previa, JdbcClient, catálogo y tarifas vigentes de simulación, cálculo autoritativo en servidor. Nueva prueba de precisión agregada y prueba HTTP contra PostgreSQL. No hay todavía emisión, CRUD, seguridad o frontend. El backend escucha únicamente en loopback y nunca transmite a SRI.

Tanda 3: borradores persistentes con cabecera, detalle e impuestos en una transacción. Control optimista de versión y prueba concurrente. Clientes disponibles en lectura. No se implementan emisión, autenticación ni CRUD completo. CI anterior: núcleo monetario aprobado, empaquetado bloqueado por HTTP 429 de Maven Central; se añade reintento limitado.

Tanda 4: primera pantalla Angular conectada a PostgreSQL/Spring mediante proxy local. Borrador, vista previa, guardado, recuperación y control de versión. Prueba Chromium contra API real, capturas de página completa en escritorio y móvil. Quedan las demás pantallas, seguridad, emisión, firma y SRI. Los imports y salidas se validarán en CI; la presentación numérica extrema queda pendiente de contrato decimal exacto.

Tanda 5: contrato HTTP decimal exacto mediante cadenas para catálogo, vista previa y borradores; el núcleo sigue usando BigDecimal. Se agrega prueba de importes grandes y carga local acotada de 40 peticiones con 5 trabajadores. CI de la tanda 3 aprobó Java, PostgreSQL, API y concurrencia; la tanda 4 y estas mejoras necesitan nueva validación.

Tanda 6: emisión local con bloqueo de factura, serie transaccional, instantáneas, forma de pago ficticia, auditoría y tarea persistente. Prueba concurrente escrita. CI anterior 47437321084 aprobó ambos trabajos, incluidos contrato decimal y carga local. Esta tanda aún no probada; no hay trabajador SRI, firma, autenticación ni pantalla de emisión.

Tanda 7: administración local de clientes y productos, altas, edición, baja lógica y validaciones. Prueba de cambio de precio exige volver a guardar antes de emitir y conserva la factura histórica. API sin autenticación y solo loopback, no desplegar. Pantallas de catálogos pendientes.

Tanda 8: dos pantallas Angular de administración, navegación entre tres módulos, búsquedas, editor, alta y baja lógica. Pruebas Chromium contra PostgreSQL y nuevas capturas completas escritas; pendiente ejecución. La emisión sigue en API local y todavía no se ofrece desde la interfaz. El control de acceso y los roles siguen pendientes.

Tanda 9: historial de comprobantes con instantáneas históricas, detalle y forma declarada; Angular permite confirmación explícita, consulta y reintento con misma UUID mientras permanezca abierta la sesión de interfaz. Aún no se persiste la UUID en el navegador al recargar; se puede consultar historial. No existe autorización SRI ni autenticación. Pruebas anteriores 47438348584 aprobadas; nuevas pruebas pendientes.

Tanda 10: Spring Security, sesión HTTP, BCrypt, roles ADMIN/FACTURADOR, protección CSRF por token de sesión, login Angular y pruebas de permisos. Las cuentas demo se crean solo mediante variables de entorno, no se restablecen. CI usa credenciales ficticias de base desechable. No es todavía un despliegue seguro comercial; HTTPS, recuperación y endurecimiento quedan fuera de esta tanda. Pruebas pendientes.

Tanda 11: la ejecución 47439206973 confirmó la emisión y la lectura histórica desde Angular, pero falló al detectar desbordamiento horizontal en 390 px. Se corrige el tamaño mínimo del grid y de los componentes, se conserva scroll interno de tablas y se verifica altura completa de PNG. La nueva prueba incluye seguridad y requiere nueva ejecución.

Tanda 12: seguridad pasó acceso anónimo, roles, CSRF y logout, pero regresión 47439646396 falló en respuesta 404 de borrador inexistente. Se permite despacho ERROR (no acceso directo al endpoint) y se añade rol admin al simulador. Implementados clave de acceso aislada, XSD local, XML y adaptador con recepción persistente, consulta antes de retransmisión, rechazo y respuesta perdida. 17 tablas incluyendo recepción demo. CI pendiente. No firma ni certificación.

Tanda 13: panel Angular de laboratorio en detalle histórico. Permite consultar estado de tarea, congelar escenario, procesar, recuperar respuesta y descargar XML local. Prueba navegador y dos capturas escritas. El escenario es de administrador, no existe en modo real. Pruebas pendientes.

Tanda 14: CI 47443220988 aprobó seguridad, historial móvil y simulador por API. Se añade módulo de cobros con idempotencia y bloqueo de cabecera para impedir sobrepago concurrente; prueba real escrita. Limitado a facturas autorizadas en simulación. Sin devoluciones, anticipos ni notas de crédito aún.

Tanda 15: monitor de facturación con agregados SQL y fecha de documento; panel de cobros integrado en historial, registro parcial, saldo y estado. Prueba UI de facturador y cuatro capturas nuevas. No es un informe contable, no hay reembolsos. CI 47443382896 aprobó simulador desde Angular. Nueva revisión pendiente.

Tanda 16: corrección total exclusivamente local de factura autorizada sin pagos, con serie independiente, UUID, auditoría, detalle referenciado y bloqueo compartido con cobros. Panel Angular y prueba API escrita. No implementa XML/recepción de nota de crédito oficial. Pendiente verificación.

CI 47444005563: compilación Angular detectó NG8009 en track del panel de cobros. Se calcula la clave en la expresión iterable y se usa solo la variable local de iteración. No se altera el comportamiento de recarga de saldo.

Tanda 17: PDF de práctica paginado desde datos históricos, Apache PDFBox 3.0.8, descarga en historial y prueba de 100 detalles. Marca SIN VALIDEZ TRIBUTARIA en cada página. No es RIDE oficial. Evidencia de PDF descargada por CI y revisión visual aún pendientes.

Tanda 18: CI 47444330467 aprobó cobros, monitor y corrección local. CI del PDF aprobó unidad, integración aún en curso al iniciar esta tanda. Se incorpora pantalla y API de configuración de emisor ficticio, series y tarifas de solo lectura, acceso ADMIN y prueba de preservación de instantáneas. Guía principal actualizada.

Tanda 19: CI 47444504231 aprobó PDF y regresión full stack. Se localizaron los enlaces oficiales a paquetes XSD/XML; descarga directa bloqueada en entorno de edición. Se agrega script de adquisición con límites de tamaño, inventario y SHA-256 y workflow independiente. No se han validado ni archivado todavía los bytes del SRI. No se habilita conexión tributaria.

Tanda 20: CI 47445031191 aprobó configuración y regresión. CI 47445225203 adquirió los ZIP originales oficiales; se verificaron 14 huellas y se fijaron los dos XSD seleccionados en HUELLAS_SRI.json. Falta dependencia de firma en ZIP. Se agrega laboratorio Java con muestras estructurales y verificación separada contra XSD intactos, con resolución local exclusiva de XMLDSig. Resultados de nueva prueba pendientes. No es generación comercial ni firma XAdES.

Tanda 21: CI 47445864210 aprobó las dos muestras estructurales y ejemplos oficiales contra XSD; CI 47445864206 aprobó regresión. Se congela SHA-256 de XMLDSig y se incorpora firma de laboratorio con PKCS12 temporal, propiedades XAdES y tres referencias; pruebas de integridad y validación XSD firmada pendientes. Diferencia RSA-SHA256 frente a RSA-SHA1 de ficha técnica, sin afirmar compatibilidad SRI.

Tanda 22: contratos SOAP 1.1 de recepción y autorización con datos sintéticos; Base64, correlación de clave, mensajes, estados, ambiente, SOAP Fault y campos duplicados. Prueba local sin sockets escrita; CI pendiente. No hay transporte real ni certificación.

Tanda 23: CI 47450615301, 47450615310 y 47450615377 aprobados: firma, XSD, SOAP, regresión integral y CodeTrace anterior. Se incorpora categoría independiente v20 y versión 0.6.0-SNAPSHOT; pruebas de extracción, práctica y escena pendientes. Los XSD originales se consultan por separado hasta revisar redistribución.

CI 47451250632 detectó exclusión Maven de .gitignore y dos expectativas v19 obsoletas. Se retiran solo los .gitignore del catálogo empaquetado y se actualiza expectativa de caché v20. No se modifican referencias antiguas.

Tanda 24: candidato 47451601519 aprobó 298 tests (8 skips) y smoke de cinco lenguajes; artefacto offline 15902223146 contiene 183 referencias y 31 huellas comprobadas de nuevo. La captura anterior abrió la referencia directamente y mostró árbol vacío. Se mejora smoke para usar activateReference y esperar el índice normal. Empaquetado Windows pendiente de confirmación.

CI 47451601519 compiló Windows pero el verificador PowerShell quedó corrupto por sustitución de texto. Reconstruido desde el script anterior íntegro con inserción literal; se añade parseo previo al paquete. La aprobación estructural todavía requiere ejecución nueva.

Tanda 25: CI 47452247920 conservó ambos paquetes en 853766f; 183 y 384 referencias, 31 y 48 huellas verificadas, 17 locks. Candidato pasa a compilar desde referencias versionadas. Smoke mejorado separa apertura y captura para permitir pulsos gráficos y evitar mostrar el spinner inicial. Verificación de esta última revisión pendiente.

Tanda 26: CI 47452148258 aprobó el candidato Windows con artefactos importados. CI 47452559076 y 47452559175 aprobaron facturador y CodeTrace desde referencias versionadas. CI 47452559099 aprobó Linux pero Windows detectó SHA-256 distinto en package-lock.json por conversión de finales de línea. Se fija la conservación exacta de los archivos de evidencia mediante .gitattributes, se actualizan las guías de reconstrucción y se añade EJECUCION.md y mapa de pruebas. La nueva validación Windows queda pendiente. No se publica release.
