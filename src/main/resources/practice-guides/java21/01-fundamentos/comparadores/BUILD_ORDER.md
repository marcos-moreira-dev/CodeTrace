# Comparadores encadenados

Producto es un record interno. Comparator ordena por precio y luego por código, no filtra. Los precios double son solo datos didácticos.

Archivos de esta unidad: `ComparadoresEncadenados.java`.

## Bottom-up
Record Producto → datos → comparador de precio → desempate por código → sort e impresión.

## Top-down
Predice el orden B,C,A; escribe el comparador que lo produce.

## Híbrido y comprobación
Cambia el orden de entrada y comprueba que el desempate conserva B antes de C.

Trabaja en una copia. Usa las instrucciones de compilación de las cabeceras de las fuentes. Cuando no haya main, crea un cliente temporal fuera de la biblioteca. Los ejemplos independientes no requieren inventar dependencias ni separar los tipos internos en archivos adicionales.
