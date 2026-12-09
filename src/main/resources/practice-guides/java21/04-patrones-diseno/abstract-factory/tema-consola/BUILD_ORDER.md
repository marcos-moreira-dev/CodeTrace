# Abstract Factory — Java 21

## Concepto

Una fábrica produce dos representaciones del mismo tema. Boton y Dialogo son interfaces funcionales; las fábricas concretas devuelven lambdas. No se crean controles gráficos.

## Bottom-up

1. `Boton.java` — Declarar pintar de Boton.
2. `Dialogo.java` — Declarar pintar de Dialogo.
3. `Fabrica.java` — Definir los dos métodos de creación.
4. `FabricaClara.java` — Implementar ambos productos claros.
5. `FabricaOscura.java` — Implementar ambos productos oscuros.
6. `MainAbstractFactory.java` — Consumir ambos productos mediante pantalla(Fabrica) y comparar familias.

## Top-down

1. `MainAbstractFactory.java` — Bosquejar el uso y resultado: Consumir ambos productos mediante pantalla(Fabrica) y comparar familias.
2. `FabricaOscura.java` — Implementar ambos productos oscuros.
3. `FabricaClara.java` — Implementar ambos productos claros.
4. `Fabrica.java` — Definir los dos métodos de creación.
5. `Dialogo.java` — Declarar pintar de Dialogo.
6. `Boton.java` — Declarar pintar de Boton.
7. `MainAbstractFactory.java` — Completar el cliente y comprobar.

Los bocetos pueden no compilar hasta completar todos los contratos y clases requeridos. Conserva los tipos internos en su archivo original.

## Híbrido

1. Reconstruir el contrato y un colaborador mínimo.
2. Completar las restantes responsabilidades y comprobar un caso pequeño.
3. Ejecutar el cliente original y contrastar su comportamiento.

## Comprobación

Desde PowerShell en una copia de esta unidad, con JDK 21:

```powershell
javac --release 21 -encoding UTF-8 -d out Boton.java Dialogo.java Fabrica.java FabricaClara.java FabricaOscura.java MainAbstractFactory.java
java -cp out codetrace.practica.patrones.abstractfactory.MainAbstractFactory
```

Si falla javac, no ejecutes el cliente.

Resultado esperado:

```text
[ OK ] / Ventana clara
< OK > / Ventana oscura
```

## Reto

Añadir un tema en una copia sin modificar pantalla.

Esta guía se consulta, no se mecanografía.
