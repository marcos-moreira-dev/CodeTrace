# Lista simple — Java 21

## Concepto

Insertar en cabeza enlaza el primero anterior. La API expone inserción y tamaño, no recorrido ni acceso por índice.

## Bottom-up

1. `ListaSimple.java` — Nodo, primero, cantidad, insertarInicio y size.
2. `MainListaSimple.java` — Comprobar tamaño cero; insertar Matemática,Estructuras,Redes y comprobar tres.

## Top-down

1. `MainListaSimple.java` — Bosquejar el uso y resultado: Comprobar tamaño cero; insertar Matemática,Estructuras,Redes y comprobar tres.
2. `ListaSimple.java` — Nodo, primero, cantidad, insertarInicio y size.
3. `MainListaSimple.java` — Completar el cliente y verificar.

Los bocetos pueden no compilar hasta completar dependencias. Los tipos internos permanecen en su archivo original.

## Híbrido

1. Reconstruir una operación mínima y probarla en una copia.
2. Completar las operaciones e invariantes.
3. Ejecutar el cliente original y contrastar los resultados.

## Comprobación

Desde PowerShell en una copia de esta carpeta, con JDK 21:

```powershell
javac --release 21 -encoding UTF-8 -d out ListaSimple.java MainListaSimple.java
java -cp out MainListaSimple
```

Si falla javac, no ejecutes el cliente.

Salida esperada:

```text
Elementos insertados: 3
```

## Reto

Dibujar Redes→Estructuras→Matemática→null; el cliente no inspecciona los enlaces.

Esta guía se consulta, no se mecanografía.

## Diagrama explicativo

![Estructura del ejemplo](estructura.svg)
