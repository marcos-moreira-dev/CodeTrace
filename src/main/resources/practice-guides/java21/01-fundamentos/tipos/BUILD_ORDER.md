# Contratos y records — Java 21

## Concepto

Contrato.java declara calcular y un método default aplica; Persona.java valida edad y expone esMayorDeEdad. Son independientes y ninguno tiene main.

## Bottom-up

1. `Contrato.java`: declarar firma calcular y método default aplica.
2. `Persona.java`: definir record, constructor compacto y esMayorDeEdad.

## Top-down

1. `Contrato.java`: bosquejar una operación sobre subtotal y cuándo aplica; deducir firma.
2. `Persona.java`: bosquejar mayoría de edad y rechazo de edad negativa; completar record.

Los bocetos pueden no compilar hasta completar sus colaboradores. No se crean archivos adicionales para separar tipos internos.

## Híbrido y comprobación

Reconstruye primero un caso mínimo, completa la unidad y comprueba el ejemplo. En PowerShell, desde una copia de esta carpeta, con JDK 21:

```powershell
javac --release 21 -encoding UTF-8 -d out Contrato.java Persona.java

```

No hay punto de entrada: la comprobación original es de compilación. Usa un cliente temporal en una copia para observar comportamiento.

Resultado esperado:

```text
Sin salida propia. En un cliente temporal Persona("Ada",18).esMayorDeEdad() devuelve true; una edad negativa se rechaza.
```

## Reto

Implementar Contrato con una lambda en una copia; probar aplica(0).

Esta guía se consulta, no se mecanografía.
