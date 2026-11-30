REM CodeTrace | Referencia: Windows 10/11 CMD
REM Ejecutar: cmd /c maximo_iterativo.cmd
REM Desde la carpeta del ejercicio.

@echo off
setlocal EnableExtensions EnableDelayedExpansion
REM Cliente de un barrido secuencial para encontrar el máximo.
REM Se mantienen un candidato y una invariante: tras procesar k
REM datos, !maximo! es el mayor de los k leídos. O(n) iteraciones,
REM memoria O(1), sin estructuras inventadas para un archivo batch.
REM El valor inicial es menor que todos los datos del ejemplo.
set /a maximo=-2147483647 >nul
REM Cada comparación mantiene el máximo de los elementos examinados.
for %%I in (8 12 3 25 10) do (
    if %%I GTR !maximo! set /a maximo=%%I >nul
)
echo Maximo: !maximo!
endlocal

REM Salida esperada:
REM   Maximo: 25
