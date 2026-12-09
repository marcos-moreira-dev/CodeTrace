# Records y enums — Java 21

## Concepto

Estado representa valores cerrados; Pedido es un record que depende de Estado y valida datos en el constructor compacto. La inmutabilidad de records es superficial. No hay transición automática de estados.

## Bottom-up

1. `Estado.java`: declarar RECIBIDO, PREPARANDO, ENTREGADO.
2. `Pedido.java`: definir componentes y validar código, total finito no negativo y estado.
3. `RecordsYEnums.java`: crear dos pedidos y comprobar rechazos.

## Top-down

1. `RecordsYEnums.java`: bosquejar los pedidos válidos e inválidos.
2. `Pedido.java`: deducir componentes e invariantes.
3. `Estado.java`: definir valores cerrados.
4. `Pedido.java`: completar constructor compacto.
5. `RecordsYEnums.java`: completar y comprobar.

Los bocetos pueden no compilar hasta completar sus colaboradores. No se crean archivos adicionales para separar tipos internos.

## Híbrido y comprobación

Reconstruye primero un caso mínimo, completa la unidad y comprueba el ejemplo. En PowerShell, desde una copia de esta carpeta, con JDK 21:

```powershell
javac --release 21 -encoding UTF-8 -d out Estado.java Pedido.java RecordsYEnums.java
java -cp out RecordsYEnums
```

Si falla javac, no ejecutes los clientes.

Resultado esperado:

```text
Pedido[codigo=P-001, total=12.5, estado=RECIBIDO]
Pedido[codigo=P-002, total=20.0, estado=ENTREGADO]
```

## Reto

Las pruebas de NaN y estado null no imprimen si pasan; probar también código vacío.

Esta guía se consulta, no se mecanografía.
