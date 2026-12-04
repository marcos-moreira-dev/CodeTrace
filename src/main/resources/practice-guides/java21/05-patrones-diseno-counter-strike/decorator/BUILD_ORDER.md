# Decorator: composición de avisos

El contrato texto se conserva; cada envoltorio agrega una etiqueta y delega. DecoradorAviso guarda la referencia envuelta.

## Bottom-up
1. `AvisoEquipo.java`
2. `AvisoBase.java`
3. `DecoradorAviso.java`
4. `AvisoUrgente.java`
5. `AvisoDeRonda.java`
6. `MainDecoratorCS.java`

## Top-down
Bosqueja `MainDecoratorCS.java` para entender el resultado; define los contratos y tipos anteriores, implementa sus colaboradores y vuelve al cliente.

## Híbrido
Empieza por el aviso base; añade urgente; envuelve con ronda; verifica el orden de etiquetas.

## Reto
Intercambia los envoltorios y explica por qué cambia el orden de los prefijos.

Compila desde la raíz Java 21 con los comandos de las cabeceras. Trabaja en una copia.
