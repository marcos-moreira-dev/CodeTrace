# Monolito modular mínimo

## Objetivo

Un solo proceso Spring Boot y dos módulos organizados por dominio: inventory y orders. Orders depende del contrato público de Inventory; Inventory no depende de Orders. No se usan microservicios, broker, base de datos ni red interna.

## Bottom-up

Inventory.java → InventoryController.java → OrderInput y OrderResult → OrderService.java → OrderController.java → ShopApp.java → ShopTest.java.

## Top-down

Define el caso de uso de crear pedido; identifica el contrato de consultar y reservar stock. Separa las responsabilidades por paquete.

## Híbrido

Prueba inventario por sí solo y después conecta pedidos. Mantén la dependencia unidireccional. Una reserva es atómica dentro de Inventory; no existe una transacción persistente de pedido, ni se almacenan pedidos. La aplicación es una demostración de módulos, no un ERP.

## Reto

CABLE comienza en 5. Una orden de 3 deja 2; otra de 3 devuelve 409 sin cambiar las existencias.

## Ejecución

Desde esta carpeta, `mvn test` y después `mvn spring-boot:run`. Las pruebas HTTP usan puerto aleatorio; detén la ejecución manual con Ctrl+C. Ningún proyecto necesita PostgreSQL. Trabaja en una copia.

## Diagrama explicativo

![modulos](modulos.svg)
