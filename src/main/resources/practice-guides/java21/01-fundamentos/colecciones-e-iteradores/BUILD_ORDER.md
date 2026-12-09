# Colecciones e iteradores — Java 21

## Concepto

ArrayList conserva posiciones y duplicados; LinkedHashSet conserva unicidad y orden de inserción. Iterator.remove permite eliminar el elemento recién recorrido.

## Bottom-up

1. `ColeccionesEIteradores.java`: crear lista mutable.
2. Recorrer con Iterator y eliminar ERROR mediante remove.
3. Crear LinkedHashSet e imprimir ambos resultados.

## Top-down

1. Bosquejar las dos salidas en `ColeccionesEIteradores.java`.
2. Elegir List para repeticiones, Set para unicidad y completar el recorrido.

Los bocetos pueden no compilar hasta completar sus colaboradores. No se crean archivos adicionales para separar tipos internos.

## Híbrido y comprobación

Reconstruye primero un caso mínimo, completa la unidad y comprueba el ejemplo. En PowerShell, desde una copia de esta carpeta, con JDK 21:

```powershell
javac --release 21 -encoding UTF-8 -d out ColeccionesEIteradores.java
java -cp out ColeccionesEIteradores
```

Si falla javac, no ejecutes los clientes.

Resultado esperado:

```text
Con repeticiones: [OK, OK, PENDIENTE]
Sin repeticiones: [OK, PENDIENTE]
```

## Reto

Añadir otro ERROR en una copia y comprobar su eliminación.

Esta guía se consulta, no se mecanografía.
