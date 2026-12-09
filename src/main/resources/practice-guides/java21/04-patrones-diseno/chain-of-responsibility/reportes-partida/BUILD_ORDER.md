# Chain of Responsibility — Java 21

## Concepto

El evento tiene tipo y detalle válido. Cada eslabón responde si corresponde o delega al siguiente; una categoría sin responsable produce un mensaje explícito. No es difusión a todos los receptores.

## Bottom-up

1. `TipoEvento.java` — Definir las cuatro categorías.
2. `EventoPartida.java` — Definir record y validación.
3. `ManejadorEvento.java` — Definir atender, enlazar y delegar.
4. `ManejadorObjetivo.java` — Atender OBJETIVO.
5. `ManejadorReconocimiento.java` — Atender ENEMIGO.
6. `ManejadorEquipamiento.java` — Atender EQUIPAMIENTO.
7. `MainCadenaResponsabilidad.java` — Enlazar los tres manejadores y verificar cuatro eventos.

## Top-down

1. `MainCadenaResponsabilidad.java` — Bosquejar el uso y resultado: Enlazar los tres manejadores y verificar cuatro eventos.
2. `ManejadorEquipamiento.java` — Atender EQUIPAMIENTO.
3. `ManejadorReconocimiento.java` — Atender ENEMIGO.
4. `ManejadorObjetivo.java` — Atender OBJETIVO.
5. `ManejadorEvento.java` — Definir atender, enlazar y delegar.
6. `EventoPartida.java` — Definir record y validación.
7. `TipoEvento.java` — Definir las cuatro categorías.
8. `MainCadenaResponsabilidad.java` — Completar el cliente y comprobar.

Los bocetos pueden no compilar hasta completar todos los contratos y clases requeridos. Conserva los tipos internos en su archivo original.

## Híbrido

1. Reconstruir el contrato y un colaborador mínimo.
2. Completar las restantes responsabilidades y comprobar un caso pequeño.
3. Ejecutar el cliente original y contrastar su comportamiento.

## Comprobación

Desde PowerShell en una copia de esta unidad, con JDK 21:

```powershell
javac --release 21 -encoding UTF-8 -d out TipoEvento.java EventoPartida.java ManejadorEvento.java ManejadorObjetivo.java ManejadorReconocimiento.java ManejadorEquipamiento.java MainCadenaResponsabilidad.java
java -cp out codetrace.practica.patrones.cadena.MainCadenaResponsabilidad
```

Si falla javac, no ejecutes el cliente.

Resultado esperado:

```text
Objetivo: rehén virtual rescatado
Reconocimiento: rival visto en el minimapa
Equipamiento: MP9 registrado en inventario virtual
Sin responsable: señal desconocida
```

## Reto

Trazar el paso del caso OTRO por los tres eslabones.

Esta guía se consulta, no se mecanografía.
