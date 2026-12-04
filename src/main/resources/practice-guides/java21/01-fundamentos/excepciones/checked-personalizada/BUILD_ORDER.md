# Excepción checked del dominio

La excepción contiene solicitado y disponible. Cuenta protege saldo no negativo; el cliente maneja el rechazo.

Archivos de esta unidad: `SaldoInsuficienteException.java`, `Cuenta.java`, `MainExcepcionChecked.java`.

## Bottom-up
SaldoInsuficienteException.java → Cuenta.java → MainExcepcionChecked.java.

## Top-down
MainExcepcionChecked.java (boceto de retirar y catch) → contrato de Cuenta.java → SaldoInsuficienteException.java → completar Cuenta y cliente.

## Híbrido y comprobación
Saldo inicial 100, retiro 30, rechazo de 200. Comprueba que se conservan 70 unidades.

Trabaja en una copia. Usa las instrucciones de compilación de las cabeceras de las fuentes. Cuando no haya main, crea un cliente temporal fuera de la biblioteca. Los ejemplos independientes no requieren inventar dependencias ni separar los tipos internos en archivos adicionales.
