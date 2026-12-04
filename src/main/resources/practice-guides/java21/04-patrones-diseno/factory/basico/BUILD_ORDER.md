# Fábrica simple — guía de construcción

**Objetivo:** Centralizar la creación de un mensaje.

Factory es un método estático de creación; no es el Factory Method GoF basado en herencia. Correo simula enviar mediante un String.

## Bottom-up — recomendado para una primera reconstrucción

1. `Mensaje.java`
2. `Correo.java`
3. `Factory.java`
4. `MainFactoryBasica.java`

## Top-down — bosquejar antes de implementar

1. `MainFactoryBasica.java`
2. `Factory.java`
3. `Mensaje.java`
4. `Correo.java`

El cliente inicial es un boceto: puede no compilar hasta completar sus colaboradores. Vuelve al cliente para verificar el comportamiento.

## Híbrido

Crea el contrato y Correo; prueba su mensaje; mueve la construcción a Factory.

## Verificación

Compila la unidad completa con el comando de sus cabeceras, en una copia. Ejecuta su cliente; conserva las salidas y las comprobaciones existentes.

**Reto:** Cambia el destinatario ficticio y verifica la salida.
