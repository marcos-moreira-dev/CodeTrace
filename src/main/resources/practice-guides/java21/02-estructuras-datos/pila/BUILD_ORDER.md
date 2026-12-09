# Pila LIFO — Java 21

## Concepto

Arreglo Object de capacidad fija 16. Apilar y desapilar son O(1); desapilar limpia la celda y convierte a T. No redimensiona.

## Bottom-up

1. `Pila.java` — Datos, cantidad, apilar, desapilar y size.
2. `MainPila.java` — Apilar A,B,C; extraer C y B; comprobar tamaño uno.

## Top-down

1. `MainPila.java` — Bosquejar el uso y resultado: Apilar A,B,C; extraer C y B; comprobar tamaño uno.
2. `Pila.java` — Datos, cantidad, apilar, desapilar y size.
3. `MainPila.java` — Completar el cliente y verificar.

Los bocetos pueden no compilar hasta completar dependencias. Los tipos internos permanecen en su archivo original.

## Híbrido

1. Reconstruir una operación mínima y probarla en una copia.
2. Completar las operaciones e invariantes.
3. Ejecutar el cliente original y contrastar los resultados.

## Comprobación

Desde PowerShell en una copia de esta carpeta, con JDK 21:

```powershell
javac --release 21 -encoding UTF-8 -d out Pila.java MainPila.java
java -cp out MainPila
```

Si falla javac, no ejecutes el cliente.

Salida esperada:

```text
LIFO comprobado
```

## Reto

Probar extracción vacía y saturación en una copia.

Esta guía se consulta, no se mecanografía.
