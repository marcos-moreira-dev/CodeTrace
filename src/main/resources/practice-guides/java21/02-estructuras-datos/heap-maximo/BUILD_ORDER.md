# Heap máximo — Java 21

## Concepto

Cada padre es mayor o igual a sus hijos. El arreglo no está ordenado globalmente. Insertar asciende y extraer hunde la raíz.

## Bottom-up

1. `HeapMaximo.java` — Datos, insertar, extraer, vacio e intercambiar.
2. `MainHeapMaximo.java` — Insertar 4,1,9,7,2 y extraer 9,7,4,2,1.

## Top-down

1. `MainHeapMaximo.java` — Bosquejar el uso y resultado: Insertar 4,1,9,7,2 y extraer 9,7,4,2,1.
2. `HeapMaximo.java` — Datos, insertar, extraer, vacio e intercambiar.
3. `MainHeapMaximo.java` — Completar el cliente y verificar.

Los bocetos pueden no compilar hasta completar dependencias. Los tipos internos permanecen en su archivo original.

## Híbrido

1. Reconstruir una operación mínima y probarla en una copia.
2. Completar las operaciones e invariantes.
3. Ejecutar el cliente original y contrastar los resultados.

## Comprobación

Desde PowerShell en una copia de esta carpeta, con JDK 21:

```powershell
javac --release 21 -encoding UTF-8 -d out HeapMaximo.java MainHeapMaximo.java
java -cp out codetrace.practica.estructuras.heapmaximo.MainHeapMaximo
```

Si falla javac, no ejecutes el cliente.

Salida esperada:

```text
Max heap verificado
```

## Reto

Dibujar el árbol; el padre existe para i>0.

Esta guía se consulta, no se mecanografía.
