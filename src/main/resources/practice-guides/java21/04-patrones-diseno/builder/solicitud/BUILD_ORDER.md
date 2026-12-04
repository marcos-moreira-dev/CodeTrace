# Builder — guía de construcción

**Objetivo:** Construir una solicitud HTTP ficticia con pasos opcionales.

Solicitud es un record. Builder permanece dentro de Solicitud porque solo construye ese tipo. No hay petición HTTP real.

## Bottom-up — recomendado para una primera reconstrucción

1. `Solicitud.java`
2. `MainBuilder.java`

## Top-down — bosquejar antes de implementar

1. `MainBuilder.java`
2. `Solicitud.java`

El cliente inicial es un boceto: puede no compilar hasta completar sus colaboradores. Vuelve al cliente para verificar el comportamiento.

## Híbrido

Empieza con una solicitud mínima; agrega el Builder anidado, sus opciones y una validación final; comprueba el cliente.

## Verificación

Compila la unidad completa con el comando de sus cabeceras, en una copia. Ejecuta su cliente; conserva las salidas y las comprobaciones existentes.

**Reto:** Construye una solicitud GET sin cabeceras y otra POST con una cabecera.
