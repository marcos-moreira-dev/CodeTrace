# Abstract Factory — Java 21

## Concepto y papel en el integrador

Una fábrica construye dos productos coherentes por tema. Las cuatro implementaciones concretas producen texto, no controles gráficos.

Este patrón aporta colaboradores a la partida principal. El Main local es una demostración independiente, no es invocado por la fachada.

## Bottom-up

1. `EtiquetaMarcador.java` — Declarar dibujar para puntos.
2. `EtiquetaInventario.java` — Declarar dibujar para inventario.
3. `FabricaHud.java` — Declarar ambos métodos de creación.
4. `MarcadorClaro.java` — Implementar marcador claro.
5. `InventarioClaro.java` — Implementar inventario claro.
6. `MarcadorOscuro.java` — Implementar marcador oscuro.
7. `InventarioOscuro.java` — Implementar inventario oscuro.
8. `FabricaHudClara.java` — Componer la familia clara.
9. `FabricaHudOscura.java` — Componer la familia oscura.
10. `MainAbstractFactoryCS.java` — Recorrer ambas fábricas y presentar cinco puntos y una ficha virtual.

## Top-down

1. `MainAbstractFactoryCS.java` — Bosquejar el resultado: Recorrer ambas fábricas y presentar cinco puntos y una ficha virtual.
2. `FabricaHudOscura.java` — Componer la familia oscura.
3. `FabricaHudClara.java` — Componer la familia clara.
4. `InventarioOscuro.java` — Implementar inventario oscuro.
5. `MarcadorOscuro.java` — Implementar marcador oscuro.
6. `InventarioClaro.java` — Implementar inventario claro.
7. `MarcadorClaro.java` — Implementar marcador claro.
8. `FabricaHud.java` — Declarar ambos métodos de creación.
9. `EtiquetaInventario.java` — Declarar dibujar para inventario.
10. `EtiquetaMarcador.java` — Declarar dibujar para puntos.
11. `MainAbstractFactoryCS.java` — Completar el cliente y verificar.

Los bocetos pueden no compilar hasta completar los contratos y clases requeridos.

## Híbrido y comprobación

Reconstruir primero el contrato y un caso pequeño; después completar la demostración. Desde PowerShell en una copia de esta subcarpeta con JDK 21:

```powershell
javac --release 21 -encoding UTF-8 -d out EtiquetaMarcador.java EtiquetaInventario.java FabricaHud.java MarcadorClaro.java InventarioClaro.java MarcadorOscuro.java InventarioOscuro.java FabricaHudClara.java FabricaHudOscura.java MainAbstractFactoryCS.java
java -cp out codetrace.practica.counterstrike.abstractfactory.MainAbstractFactoryCS
```

Resultado esperado:

```text
Claro: [CLARO] CT=5 | [CLARO] equipo=MP9
Oscuro: [OSCURO] CT=5 | [OSCURO] equipo=MP9
```

## Reto

Añadir un tema sin cambiar el contrato del consumidor.

Esta guía se consulta, no se mecanografía.

## Diagrama explicativo

![Familias de productos](familias.svg)
