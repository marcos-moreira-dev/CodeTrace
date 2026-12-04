# Observer — guía de construcción

**Objetivo:** Publicar un evento a varios interesados.

Evento lleva el mensaje. CentroEventos mantiene una lista de Observador y llama actualizar al publicar. La lambda del cliente implementa el contrato.

## Bottom-up — recomendado para una primera reconstrucción

1. `Evento.java`
2. `Observador.java`
3. `CentroEventos.java`
4. `MainObserver.java`

## Top-down — bosquejar antes de implementar

1. `MainObserver.java`
2. `CentroEventos.java`
3. `Observador.java`
4. `Evento.java`

El cliente inicial es un boceto: puede no compilar hasta completar sus colaboradores. Vuelve al cliente para verificar el comportamiento.

## Híbrido

Crea Evento y un observador; implementa el registro y publicación; conecta un segundo observador.

## Verificación

Compila la unidad completa con el comando de sus cabeceras, en una copia. Ejecuta su cliente; conserva las salidas y las comprobaciones existentes.

**Reto:** Registra dos observadores y verifica que ambos reciben el mismo evento.

## Diagrama explicativo

![Flujo del patrón](flujo.svg)
