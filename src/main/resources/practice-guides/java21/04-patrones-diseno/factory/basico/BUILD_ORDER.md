# Fábrica simple — Java 21

## Concepto

Factory.crear construye Correo y devuelve Mensaje. No hay jerarquía de creadores ni un correo realmente enviado.

## Bottom-up

1. `Mensaje.java` — Declarar enviar.
2. `Correo.java` — Definir record Correo y resultado textual.
3. `Factory.java` — Implementar crear(destino).
4. `MainFactoryBasica.java` — Obtener el contrato Mensaje y mostrar el resultado.

## Top-down

1. `MainFactoryBasica.java` — Bosquejar el uso y resultado: Obtener el contrato Mensaje y mostrar el resultado.
2. `Factory.java` — Implementar crear(destino).
3. `Correo.java` — Definir record Correo y resultado textual.
4. `Mensaje.java` — Declarar enviar.
5. `MainFactoryBasica.java` — Completar el cliente y comprobar.

Los bocetos pueden no compilar hasta completar todos los contratos y clases requeridos. Conserva los tipos internos en su archivo original.

## Híbrido

1. Reconstruir el contrato y un colaborador mínimo.
2. Completar las restantes responsabilidades y comprobar un caso pequeño.
3. Ejecutar el cliente original y contrastar su comportamiento.

## Comprobación

Desde PowerShell en una copia de esta unidad, con JDK 21:

```powershell
javac --release 21 -encoding UTF-8 -d out Mensaje.java Correo.java Factory.java MainFactoryBasica.java
java -cp out MainFactoryBasica
```

Si falla javac, no ejecutes el cliente.

Resultado esperado:

```text
Correo a cliente@example.invalid
```

## Reto

Contrastar con Factory Method.

Esta guía se consulta, no se mecanografía.
