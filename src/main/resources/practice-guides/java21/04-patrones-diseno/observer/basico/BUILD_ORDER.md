# Observer básico — guía de construcción

**Objetivo:** Avisar a oyentes cuando cambia un valor.

Escucha declara alCambiar; Observador guarda el valor y avisa a cada oyente. El cliente registra dos lambdas.

## Bottom-up — recomendado para una primera reconstrucción

1. `Escucha.java`
2. `Observador.java`
3. `MainObservadorBasico.java`

## Top-down — bosquejar antes de implementar

1. `MainObservadorBasico.java`
2. `Observador.java`
3. `Escucha.java`

El cliente inicial es un boceto: puede no compilar hasta completar sus colaboradores. Vuelve al cliente para verificar el comportamiento.

## Híbrido

Crea el estado y una escucha; añade la lista de escuchas y notifica cuando cambie el valor.

## Verificación

Compila la unidad completa con el comando de sus cabeceras, en una copia. Ejecuta su cliente; conserva las salidas y las comprobaciones existentes.

**Reto:** Actualiza dos veces y predice las notificaciones.
