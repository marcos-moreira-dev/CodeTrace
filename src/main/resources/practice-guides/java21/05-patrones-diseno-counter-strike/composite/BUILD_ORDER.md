# Composite — Java 21

## Concepto y papel en el integrador

Una interfaz sealed permite hojas y carpetas. La hoja cuenta uno; la carpeta suma recursivamente. Solo se rechaza ciclo directo, se presupone un árbol acíclico. No se lee el disco.

Este patrón aporta colaboradores a la partida principal. El Main local es una demostración independiente, no es invocado por la fachada.

## Bottom-up

1. `RecursoMapa.java` — Declarar contar y tipos permitidos.
2. `ArchivoMapa.java` — Definir hoja.
3. `CarpetaMapa.java` — Definir hijos, agregar y contar.
4. `MainCompositeCS.java` — Crear árbol ficticio de tres mapas.

## Top-down

1. `MainCompositeCS.java` — Bosquejar el resultado: Crear árbol ficticio de tres mapas.
2. `CarpetaMapa.java` — Definir hijos, agregar y contar.
3. `ArchivoMapa.java` — Definir hoja.
4. `RecursoMapa.java` — Declarar contar y tipos permitidos.
5. `MainCompositeCS.java` — Completar el cliente y verificar.

Los bocetos pueden no compilar hasta completar los contratos y clases requeridos.

## Híbrido y comprobación

Reconstruir primero el contrato y un caso pequeño; después completar la demostración. Desde PowerShell en una copia de esta subcarpeta con JDK 21:

```powershell
javac --release 21 -encoding UTF-8 -d out RecursoMapa.java ArchivoMapa.java CarpetaMapa.java MainCompositeCS.java
java -cp out codetrace.practica.counterstrike.composite.MainCompositeCS
```

Resultado esperado:

```text
Mapas registrados: 3
```

## Reto

Comparar con los dos mapas registrados en la partida principal.

Esta guía se consulta, no se mecanografía.
