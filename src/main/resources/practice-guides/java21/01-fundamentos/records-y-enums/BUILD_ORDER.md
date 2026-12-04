# Records y enums

Estado es un conjunto cerrado; Pedido agrupa componentes y valida código, total finito no negativo y estado no nulo. RecordsYEnums crea ejemplos y comprueba rechazos. No implementa transiciones de estado ni contabilidad.

Archivos de esta unidad: `Estado.java`, `Pedido.java`, `RecordsYEnums.java`.

## Bottom-up
Estado.java → Pedido.java → RecordsYEnums.java.

## Top-down
Bosqueja dos pedidos en RecordsYEnums.java → define Estado.java → define Pedido.java → completar cliente.

## Híbrido y comprobación
Comprueba que un pedido válido se imprime y que NaN y estado null se rechazan. Double sigue siendo una simplificación didáctica.

Trabaja en una copia. Usa las instrucciones de compilación de las cabeceras de las fuentes. Cuando no haya main, crea un cliente temporal fuera de la biblioteca. Los ejemplos independientes no requieren inventar dependencias ni separar los tipos internos en archivos adicionales.
