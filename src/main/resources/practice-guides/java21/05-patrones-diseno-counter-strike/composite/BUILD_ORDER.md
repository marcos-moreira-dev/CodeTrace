# Composite: recursos virtuales

Interfaz sealed con hoja y compuesto. CarpetaMapa cuenta recursivamente. Rechaza ciclos directos; el ejemplo presupone un árbol sin ciclos indirectos.

## Bottom-up
1. `RecursoMapa.java`
2. `ArchivoMapa.java`
3. `CarpetaMapa.java`
4. `MainCompositeCS.java`

## Top-down
Bosqueja `MainCompositeCS.java` para entender el resultado; define los contratos y tipos anteriores, implementa sus colaboradores y vuelve al cliente.

## Híbrido
Crea una hoja, una carpeta con una hoja y una carpeta anidada; luego ejecuta el cliente.

## Reto
Cuenta los tres recursos del ejemplo. No crees ciclos entre carpetas.

Compila desde la raíz Java 21 con los comandos de las cabeceras. Trabaja en una copia.
