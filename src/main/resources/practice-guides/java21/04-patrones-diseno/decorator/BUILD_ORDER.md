# Decorator funcional y con estado — Java 21

## Concepto

Los envoltorios conservan Notificador.enviar. prefijar usa lambda; contar crea un objeto anónimo con contador propio, incrementado después de delegar. No hay herencia de clases concretas ni envío externo.

## Bottom-up

1. `Notificador.java` — Declarar interfaz funcional.
2. `Notificadores.java` — Definir consola, prefijar y contar.
3. `MainDecorator.java` — Componer consola, prefijo [INFO] y contador; enviar dos mensajes.

## Top-down

1. `MainDecorator.java` — Bosquejar el uso y resultado: Componer consola, prefijo [INFO] y contador; enviar dos mensajes.
2. `Notificadores.java` — Definir consola, prefijar y contar.
3. `Notificador.java` — Declarar interfaz funcional.
4. `MainDecorator.java` — Completar el cliente y comprobar.

Los bocetos pueden no compilar hasta completar todos los contratos y clases requeridos. Conserva los tipos internos en su archivo original.

## Híbrido

1. Reconstruir el contrato y un colaborador mínimo.
2. Completar las restantes responsabilidades y comprobar un caso pequeño.
3. Ejecutar el cliente original y contrastar su comportamiento.

## Comprobación

Desde PowerShell en una copia de esta unidad, con JDK 21:

```powershell
javac --release 21 -encoding UTF-8 -d out Notificador.java Notificadores.java MainDecorator.java
java -cp out codetrace.practica.decorator.MainDecorator
```

Si falla javac, no ejecutes el cliente.

Resultado esperado:

```text
Enviado: [INFO] Servicio disponible
Envíos acumulados: 1
Enviado: [INFO] Proceso finalizado
Envíos acumulados: 2
```

## Reto

Invertir envoltorios y estudiar qué ocurre si el notificador interno falla.

Esta guía se consulta, no se mecanografía.
