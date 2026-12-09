# Composite — Java 21

## Concepto

Elemento es una interfaz sealed que permite Archivo y Carpeta. Archivo devuelve tamaño; Carpeta suma recursivamente. Solo se rechaza el ciclo directo; se presupone un árbol acíclico en memoria. No consulta disco.

## Bottom-up

1. `Elemento.java` — Declarar bytes y las clases permitidas.
2. `Archivo.java` — Definir record y validar bytes.
3. `Carpeta.java` — Definir lista de hijos, agregar y suma recursiva.
4. `MainComposite.java` — Construir proyecto/src con tamaños 120,80,20.

## Top-down

1. `MainComposite.java` — Bosquejar el uso y resultado: Construir proyecto/src con tamaños 120,80,20.
2. `Carpeta.java` — Definir lista de hijos, agregar y suma recursiva.
3. `Archivo.java` — Definir record y validar bytes.
4. `Elemento.java` — Declarar bytes y las clases permitidas.
5. `MainComposite.java` — Completar el cliente y comprobar.

Los bocetos pueden no compilar hasta completar todos los contratos y clases requeridos. Conserva los tipos internos en su archivo original.

## Híbrido

1. Reconstruir el contrato y un colaborador mínimo.
2. Completar las restantes responsabilidades y comprobar un caso pequeño.
3. Ejecutar el cliente original y contrastar su comportamiento.

## Comprobación

Desde PowerShell en una copia de esta unidad, con JDK 21:

```powershell
javac --release 21 -encoding UTF-8 -d out Elemento.java Archivo.java Carpeta.java MainComposite.java
java -cp out codetrace.practica.patrones.composite.MainComposite
```

Si falla javac, no ejecutes el cliente.

Resultado esperado:

```text
Bytes: 220
```

## Reto

Explicar por qué las tres fuentes selladas deben estar disponibles al compilar.

Esta guía se consulta, no se mecanografía.
