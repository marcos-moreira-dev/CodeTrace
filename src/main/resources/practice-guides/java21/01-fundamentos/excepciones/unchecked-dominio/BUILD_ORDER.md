# Excepción unchecked del dominio

StockInsuficienteException extiende RuntimeException. Inventario valida antes de restar; el cliente puede capturar aunque el compilador no lo exija.

Archivos de esta unidad: `StockInsuficienteException.java`, `Inventario.java`, `MainExcepcionUnchecked.java`.

## Bottom-up
StockInsuficienteException.java → Inventario.java → MainExcepcionUnchecked.java.

## Top-down
Bosqueja despacho y rechazo en MainExcepcionUnchecked.java → Inventario.java → tipo de excepción → completar y probar.

## Híbrido y comprobación
Existencia 5, despacho 2, rechazo de 10: quedan 3. Checked no significa automáticamente más grave que unchecked.

Trabaja en una copia. Usa las instrucciones de compilación de las cabeceras de las fuentes. Cuando no haya main, crea un cliente temporal fuera de la biblioteca. Los ejemplos independientes no requieren inventar dependencias ni separar los tipos internos en archivos adicionales.
