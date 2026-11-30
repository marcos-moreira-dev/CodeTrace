@REM CodeTrace | Referencia: Windows CMD de Windows 10/11.
REM Ejecutar: cmd /c contar.cmd
REM Desde la carpeta del ejercicio, en una copia.

@echo off
REM Genera una secuencia aritmética desde uno hasta cinco, con incremento unitario.
for /L %%I in (1,1,5) do (
    echo Contador: %%I
)

REM Salida esperada:
REM   Contador: 1
REM   Contador: 2
REM   Contador: 3
REM   Contador: 4
REM   Contador: 5
