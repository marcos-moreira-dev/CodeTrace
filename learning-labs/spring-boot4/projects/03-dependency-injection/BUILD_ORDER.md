# Inyección de dependencias y Strategy — Spring Boot 4

## Objetivo

Una política de precios determina cómo transformar un importe según una regla comercial. Una regla estándar puede conservar el total, mientras una política de fidelidad aplica un descuento. El cliente de una política no necesita conocer el algoritmo concreto. En la biblioteca de CodeTrace, consulta primero DOMINIO.md de este proyecto.

## Preparación

Trabaja en una copia independiente. Copia `pom.xml` como configuración; no es necesario mecanografiarlo. Utiliza Java 21 y Maven. La primera resolución de dependencias puede requerir Internet. Los nombres de abajo corresponden a la vista de estudio de CodeTrace; en el repositorio Maven original las fuentes y las pruebas están bajo src/main/java y src/test/java, respectivamente.

## Bottom-up

1. `PriceRule.java` — Definir el contrato.
2. `StandardRule.java` — Implementar la política estándar.
3. `LoyaltyRule.java` — Implementar la política de fidelidad.
4. `PricingService.java` — Validar y utilizar la estrategia inyectada.
5. `PricingController.java` — Exponer GET /quotes.
6. `PricingApp.java` — Arrancar Spring.
7. `_pruebas/PricingTest.java` — Comprobar políticas y contrato HTTP.

## Top-down

1. `PricingController.java` — Bosquejar la cotización HTTP.
2. `PricingService.java` — Identificar la operación quote(cents).
3. `PriceRule.java` — Definir el contrato requerido.
4. `StandardRule.java` — Implementar una política.
5. `LoyaltyRule.java` — Implementar la otra.
6. `PricingService.java` — Completar validación e inyección con Qualifier.
7. `PricingApp.java` — Preparar arranque.
8. `_pruebas/PricingTest.java` — Verificar comportamiento.

El boceto inicial puede no compilar. Completa todos los colaboradores antes de la comprobación integral.

## Híbrido

1. Construir PriceRule y una implementación; probar el servicio sin Spring.
2. Añadir la segunda regla y contrastar resultados.
3. Conectar controlador y arranque; comprobar la selección de loyalty.

## Resultado esperado

1000 centavos producen 900 con fidelidad y 1000 con la regla estándar. En una copia, cambiar el qualifier y predecir la respuesta.

## Ejecución

Ejecuta `mvn test` desde la raíz del proyecto. Para explorar manualmente, ejecuta `mvn spring-boot:run`; detén con Ctrl+C. Las pruebas HTTP emplean puerto aleatorio.

No necesita PostgreSQL ni JavaFX.

## Diagrama explicativo

![Inyección de dependencias y Strategy](inyeccion.svg)
