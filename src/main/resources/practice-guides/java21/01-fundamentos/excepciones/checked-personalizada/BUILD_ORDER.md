# Excepción checked del dominio — Java 21

## Concepto

Cuenta conserva saldo no negativo. SaldoInsuficienteException transporta solicitado y disponible; retirar declara throws y el cliente debe capturar o propagar.

## Bottom-up

1. `SaldoInsuficienteException.java`: definir constructor y accesores.
2. `Cuenta.java`: validar saldo inicial y monto, retirar y consultar saldo.
3. `MainExcepcionChecked.java`: probar retiro válido y rechazo.

## Top-down

1. `MainExcepcionChecked.java`: bosquejar retiro y catch.
2. `Cuenta.java`: declarar contrato retirar y saldo.
3. `SaldoInsuficienteException.java`: definir los datos del rechazo.
4. `Cuenta.java`: implementar la validación antes de modificar saldo.
5. `MainExcepcionChecked.java`: completar y comprobar.

Los bocetos pueden no compilar hasta completar sus colaboradores. No se crean archivos adicionales para separar tipos internos.

## Híbrido y comprobación

Reconstruye primero un caso mínimo, completa la unidad y comprueba el ejemplo. En PowerShell, desde una copia de esta carpeta, con JDK 21:

```powershell
javac --release 21 -encoding UTF-8 -d out SaldoInsuficienteException.java Cuenta.java MainExcepcionChecked.java
java -cp out MainExcepcionChecked
```

Si falla javac, no ejecutes los clientes.

Resultado esperado:

```text
No se retiraron 200; hay 70
Saldo preservado: 70
```

## Reto

Probar monto cero y distinguir IllegalArgumentException del rechazo por saldo.

Esta guía se consulta, no se mecanografía.
