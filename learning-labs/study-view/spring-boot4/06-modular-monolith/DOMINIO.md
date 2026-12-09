# Monolito modular mínimo — dominio

## Conceptos y flujo

Un monolito modular ejecuta varios módulos de negocio dentro de un mismo proceso. Aquí inventory administra existencias y orders coordina una solicitud de pedido. Un SKU identifica el artículo; las existencias representan unidades disponibles.

Inventory ofrece operaciones públicas available y reserve. OrderService depende de esas operaciones para comprobar y reducir existencias; inventory no depende de orders. OrderInput y OrderResult representan el contrato del pedido. Los controladores exponen consultas y solicitudes HTTP.

El artículo CABLE empieza con cinco unidades. Reservar tres deja dos; una segunda solicitud de tres se rechaza sin cambiar la cantidad. La reserva sincronizada impide que dos operaciones sobre ese almacén reduzcan indebidamente las existencias. No se almacenan pedidos, no hay transacción persistente, red interna, microservicios ni ERP completo.

## Siguiente paso

Abre BUILD_ORDER.md en la misma carpeta del árbol de CodeTrace para elegir un recorrido de construcción.
