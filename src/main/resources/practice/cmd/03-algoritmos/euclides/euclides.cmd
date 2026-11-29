@REM CodeTrace | Referencia: Windows CMD de Windows 10/11.
REM Ejecutar: cmd /c euclides.cmd
REM Desde la carpeta del ejercicio.

@echo off
setlocal EnableDelayedExpansion
REM Ejemplo de Euclides sobre dos enteros positivos.
set /a a=48,b=18
REM Cada iteración conserva el MCD al sustituir a y b por b y el resto.
:repetir
if !b! EQU 0 goto mostrar
set /a resto=a%%b
set /a a=b,b=resto
goto repetir
REM Un divisor cero termina el algoritmo; a contiene el MCD.
:mostrar
echo MCD: !a!
endlocal

REM Salida esperada:
REM   MCD: 6
