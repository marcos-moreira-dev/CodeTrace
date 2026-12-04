# Abstract Factory: familias de HUD

Dos contratos de producto y una fábrica aseguran familias coherentes. Cada producto implementa dibujar; el cliente elige la familia, no cada producto.

## Bottom-up
1. `EtiquetaMarcador.java`
2. `EtiquetaInventario.java`
3. `FabricaHud.java`
4. `MarcadorClaro.java`
5. `InventarioClaro.java`
6. `MarcadorOscuro.java`
7. `InventarioOscuro.java`
8. `FabricaHudClara.java`
9. `FabricaHudOscura.java`
10. `MainAbstractFactoryCS.java`

## Top-down
Bosqueja `MainAbstractFactoryCS.java` para entender el resultado; define los contratos y tipos anteriores, implementa sus colaboradores y vuelve al cliente.

## Híbrido
Crea primero una etiqueta de marcador y una de inventario; reúne ambas en FabricaHudClara; ejecuta el cliente; repite para el tema oscuro.

## Reto
Cambia la fábrica sin modificar las llamadas dibujar.

Compila desde la raíz Java 21 con los comandos de las cabeceras. Trabaja en una copia.

![Familias de HUD](familias.svg)
