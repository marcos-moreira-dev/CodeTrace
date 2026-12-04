# Observer: actualización del marcador

MarcadorRonda mantiene suscriptores y publica el valor recibido; no es dueño del contador de victorias. PantallaEspectador presenta los datos.

## Bottom-up
1. `ObservadorPuntuacion.java`
2. `PantallaEspectador.java`
3. `MarcadorRonda.java`
4. `MainObserverCS.java`

## Top-down
Bosqueja `MainObserverCS.java` para entender el resultado; define los contratos y tipos anteriores, implementa sus colaboradores y vuelve al cliente.

## Híbrido
Define el contrato, registra un observador, publica dos puntuaciones; añade otro observador en una copia.

## Reto
Cada suscriptor recibe todas las publicaciones.

Compila desde la raíz Java 21 con los comandos de las cabeceras. Trabaja en una copia.
