# Funciones y callbacks — Java 21

## Concepto

Receptor.java y Callbacks.java colaboran. Excepciones.java, Lambdas.java y ReferenciasYCallbacks.java son ejemplos independientes. El orden entre esas cuatro unidades es de estudio, no dependencia.

## Bottom-up

1. `Excepciones.java`: definir dividir y probar divisor cero.
2. `Lambdas.java`: definir transformar con IntUnaryOperator y llamada.
3. `Receptor.java`: declarar interfaz funcional.
4. `Callbacks.java`: definir notificar y mostrar; pasar referencia y ejecutar Runnable.
5. `ReferenciasYCallbacks.java`: definir duplicar y aplicar; comparar referencia, lambda y Runnable.

## Top-down

1. `Callbacks.java`: bosquejar Hola y Lista.
2. `Receptor.java`: deducir la firma recibir.
3. `Callbacks.java`: completar implementación.
4. `Excepciones.java`: partir del rechazo esperado y definir dividir.
5. `Lambdas.java`: partir de 14 y definir transformar.
6. `ReferenciasYCallbacks.java`: partir de 14, 10 y aviso; completar los métodos.

Los bocetos pueden no compilar hasta completar sus colaboradores. No se crean archivos adicionales para separar tipos internos.

## Híbrido y comprobación

Reconstruye primero un caso mínimo, completa la unidad y comprueba el ejemplo. En PowerShell, desde una copia de esta carpeta, con JDK 21:

```powershell
javac --release 21 -encoding UTF-8 -d out Excepciones.java Lambdas.java Receptor.java Callbacks.java ReferenciasYCallbacks.java
java -cp out Excepciones
java -cp out Lambdas
java -cp out Callbacks
java -cp out ReferenciasYCallbacks
```

Si falla javac, no ejecutes los clientes.

Resultado esperado:

```text
Excepciones: Divisor cero
Lambdas: 14
Callbacks: Hola / Lista (dos líneas)
ReferenciasYCallbacks: 14 / 10 / Operación finalizada (tres líneas)
```

## Reto

Distinguir pasar comportamiento de ejecutarlo.

Esta guía se consulta, no se mecanografía.

## Diagrama explicativo

![Flujo del ejemplo](callback.svg)
