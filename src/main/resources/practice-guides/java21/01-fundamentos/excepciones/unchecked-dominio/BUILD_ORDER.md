# Excepción unchecked del dominio — Java 21

## Concepto

Inventario valida antes de disminuir unidades. StockInsuficienteException extiende RuntimeException y comunica el rechazo mediante su mensaje. El compilador no exige capturarla.

## Bottom-up

1. `StockInsuficienteException.java`: definir constructor y mensaje.
2. `Inventario.java`: validar datos, despachar y consultar disponibles.
3. `MainExcepcionUnchecked.java`: comprobar despacho y rechazo.

## Top-down

1. `MainExcepcionUnchecked.java`: bosquejar caso válido y catch.
2. `Inventario.java`: definir contrato de despacho.
3. `StockInsuficienteException.java`: definir rechazo.
4. `Inventario.java`: completar invariantes.
5. `MainExcepcionUnchecked.java`: verificar.

Los bocetos pueden no compilar hasta completar sus colaboradores. No se crean archivos adicionales para separar tipos internos.

## Híbrido y comprobación

Reconstruye primero un caso mínimo, completa la unidad y comprueba el ejemplo. En PowerShell, desde una copia de esta carpeta, con JDK 21:

```powershell
javac --release 21 -encoding UTF-8 -d out StockInsuficienteException.java Inventario.java MainExcepcionUnchecked.java
java -cp out MainExcepcionUnchecked
```

Si falla javac, no ejecutes los clientes.

Resultado esperado:

```text
Rechazo controlado: Producto A-001: solicitado 10, disponible 3
```

## Reto

Comprobar que quedan tres unidades; checked y unchecked no determinan gravedad.

Esta guía se consulta, no se mecanografía.
