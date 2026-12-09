# Monolito modular mínimo — Spring Boot 4

## Objetivo

Un monolito modular ejecuta varios módulos de negocio dentro de un mismo proceso. Aquí inventory administra existencias y orders coordina una solicitud de pedido. Un SKU identifica el artículo; las existencias representan unidades disponibles. En la biblioteca de CodeTrace, consulta primero DOMINIO.md de este proyecto.

## Preparación

Trabaja en una copia independiente. Copia `pom.xml` como configuración; no es necesario mecanografiarlo. Utiliza Java 21 y Maven. La primera resolución de dependencias puede requerir Internet. Los nombres de abajo corresponden a la vista de estudio de CodeTrace; en el repositorio Maven original las fuentes y las pruebas están bajo src/main/java y src/test/java, respectivamente.

## Bottom-up

1. `inventory/Inventory.java` — Implementar el contrato y reserva en memoria.
2. `inventory/InventoryController.java` — Exponer la consulta de existencias.
3. `orders/OrderInput.java` — Definir la entrada.
4. `orders/OrderResult.java` — Definir el resultado.
5. `orders/OrderService.java` — Validar y reservar mediante Inventory.
6. `orders/OrderController.java` — Exponer la creación del pedido.
7. `ShopApp.java` — Arrancar ambos módulos.
8. `_pruebas/ShopTest.java` — Comprobar existencias y conflicto.

## Top-down

1. `orders/OrderController.java` — Bosquejar POST /orders.
2. `orders/OrderInput.java` — Definir la solicitud.
3. `orders/OrderResult.java` — Definir el resultado.
4. `orders/OrderService.java` — Identificar la operación de reserva necesaria.
5. `inventory/Inventory.java` — Implementar consulta y reserva.
6. `inventory/InventoryController.java` — Exponer GET /inventory/{sku}.
7. `orders/OrderService.java` — Completar coordinación.
8. `ShopApp.java` — Preparar arranque.
9. `_pruebas/ShopTest.java` — Verificar los límites del dominio.

El boceto inicial puede no compilar. Completa todos los colaboradores antes de la comprobación integral.

## Híbrido

1. Construir Inventory e InventoryController; comprobar CABLE con cinco unidades.
2. Añadir records y OrderService; comprobar una reserva.
3. Conectar OrderController y ShopApp; verificar 201 y 409.

## Resultado esperado

GET /inventory/CABLE devuelve 5; POST /orders con cantidad 3 devuelve 201 y deja 2; otra solicitud de 3 devuelve 409 y conserva 2.

## Ejecución

Ejecuta `mvn test` desde la raíz del proyecto. Para explorar manualmente, ejecuta `mvn spring-boot:run`; detén con Ctrl+C. Las pruebas HTTP emplean puerto aleatorio.

No necesita PostgreSQL ni JavaFX.

## Diagrama explicativo

![Monolito modular mínimo](modulos.svg)
