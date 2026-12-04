# Chain of Responsibility — guía de construcción

**Objetivo:** Derivar un evento ficticio al responsable que sabe atenderlo.

El enum clasifica, el record transporta datos y ManejadorEvento mantiene el siguiente eslabón. Cada clase concreta decide si procesa o delega.

## Bottom-up — recomendado para una primera reconstrucción

1. `TipoEvento.java`
2. `EventoPartida.java`
3. `ManejadorEvento.java`
4. `ManejadorObjetivo.java`
5. `ManejadorReconocimiento.java`
6. `ManejadorEquipamiento.java`
7. `MainCadenaResponsabilidad.java`

## Top-down — bosquejar antes de implementar

1. `MainCadenaResponsabilidad.java`
2. `ManejadorEvento.java`
3. `EventoPartida.java`
4. `TipoEvento.java`
5. `ManejadorObjetivo.java`
6. `ManejadorReconocimiento.java`
7. `ManejadorEquipamiento.java`

El cliente inicial es un boceto: puede no compilar hasta completar sus colaboradores. Vuelve al cliente para verificar el comportamiento.

## Híbrido

Crea un tipo de evento y un manejador; agrega la delegación; añade los otros dos manejadores y el caso sin responsable.

## Verificación

Compila la unidad completa con el comando de sus cabeceras, en una copia. Ejecuta su cliente; conserva las salidas y las comprobaciones existentes.

**Reto:** Comprueba un evento OTRO y explica por qué termina sin responsable.
