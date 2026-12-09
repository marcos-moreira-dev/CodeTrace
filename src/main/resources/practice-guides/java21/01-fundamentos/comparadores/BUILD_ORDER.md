# Comparadores encadenados — Java 21

## Concepto

Comparator ordena por precio y luego por código; no filtra. Producto es un record interno. double se utiliza solo como dato didáctico.

## Bottom-up

1. `ComparadoresEncadenados.java`: definir record Producto.
2. Preparar datos; crear comparador por precio y desempate por código.
3. Ordenar e imprimir.

## Top-down

1. Predecir B,C,A en `ComparadoresEncadenados.java`.
2. Deducir record y comparador; completar la lista y sort.

Los bocetos pueden no compilar hasta completar sus colaboradores. No se crean archivos adicionales para separar tipos internos.

## Híbrido y comprobación

Reconstruye primero un caso mínimo, completa la unidad y comprueba el ejemplo. En PowerShell, desde una copia de esta carpeta, con JDK 21:

```powershell
javac --release 21 -encoding UTF-8 -d out ComparadoresEncadenados.java
java -cp out ComparadoresEncadenados
```

Si falla javac, no ejecutes los clientes.

Resultado esperado:

```text
Producto[codigo=B, nombre=Resistencia, precio=0.1]
Producto[codigo=C, nombre=Cable, precio=0.1]
Producto[codigo=A, nombre=Sensor, precio=3.5]
```

## Reto

Cambiar el orden de entrada y comprobar el desempate.

Esta guía se consulta, no se mecanografía.
