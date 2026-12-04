# Estado de implementación

Tanda 1: dominio, decisiones, 16 tablas PostgreSQL, datos de simulación, consultas y pruebas SQL, núcleo de cálculo Java con siete pruebas unitarias escritas, diagrama de contexto. CI configurado. Pendientes resultados de ejecución.

El código aún no implementa la emisión, persistencia Java, autenticación, Angular, PDF, firma, ni SRI. No se modifican la biblioteca, la versión Maven raíz, ni la rama Angular 0.5.0.

Tanda 2: API REST de solo lectura y vista previa, JdbcClient, catálogo y tarifas vigentes de simulación, cálculo autoritativo en servidor. Nueva prueba de precisión agregada y prueba HTTP contra PostgreSQL. No hay todavía emisión, CRUD, seguridad o frontend. El backend escucha únicamente en loopback y nunca transmite a SRI.
