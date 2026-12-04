# Chain of Responsibility: avisos

Enum y record representan el mensaje. ManejadorAviso conserva el siguiente eslabón; cada implementación atiende o delega. La cadena debe ser acíclica.

## Bottom-up
1. `TipoAviso.java`
2. `AvisoRonda.java`
3. `ManejadorAviso.java`
4. `ManejadorRescate.java`
5. `ManejadorReconocimiento.java`
6. `ManejadorInventario.java`
7. `MainCadenaCS.java`

## Top-down
Bosqueja `MainCadenaCS.java` para entender el resultado; define los contratos y tipos anteriores, implementa sus colaboradores y vuelve al cliente.

## Híbrido
Crea un aviso, un manejador y un caso sin responsable; agrega los otros manejadores y comprueba el cliente.

## Reto
Un aviso OTRO llega al final sin un responsable. No confundir delegación con publicación a todos.

Compila desde la raíz Java 21 con los comandos de las cabeceras. Trabaja en una copia.
