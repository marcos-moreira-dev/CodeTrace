# Búsqueda binaria — Java 21

## Concepto

Requiere un arreglo ascendente. Reduce el intervalo inclusivo por comparación. Devuelve un índice coincidente o -1, no necesariamente la primera aparición.

## Bottom-up

1. `BusquedaBinaria.java` — Definir buscar, extremos, medio y reducción.
2. `MainBusquedaBinaria.java` — Comparar búsqueda de 9 con Arrays.binarySearch y comprobar ausencia de 8.

## Top-down

1. `MainBusquedaBinaria.java` — Bosquejar el caso: Comparar búsqueda de 9 con Arrays.binarySearch y comprobar ausencia de 8.
2. `BusquedaBinaria.java` — Definir buscar, extremos, medio y reducción.
3. `MainBusquedaBinaria.java` — Completar y verificar.

Los bocetos pueden no compilar hasta completar los módulos.

## Híbrido y comprobación

Reconstruir primero un caso pequeño; completar el algoritmo y verificar casos límite. Desde PowerShell en una copia de esta carpeta con JDK 21:

```powershell
javac --release 21 -encoding UTF-8 -d out BusquedaBinaria.java MainBusquedaBinaria.java
java -cp out MainBusquedaBinaria
```

Si falla javac, no ejecutes el cliente.

Resultado esperado:

```text
Índice: 4; inexistente: -1
```

## Reto

Probar arreglo vacío y duplicados.

Esta guía se consulta, no se mecanografía.
