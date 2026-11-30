REM CodeTrace | Referencia: Windows 10/11 CMD
REM Ejecutar: cmd /c conteo.cmd
REM Desde la carpeta del ejercicio, en una copia.

@echo off
setlocal EnableExtensions EnableDelayedExpansion
REM Cliente de conteo iterativo y acumulación con FOR.
REM CMD resulta útil para automatizar tareas del sistema, no para
REM implementar complejos árboles o heaps. Aquí la cuenta recorre
REM secuencialmente los elementos: costo O(n) en iteraciones.
set "total=0"
REM Acumula cada valor en la suma parcial sin necesitar conservar los datos procesados.
for %%I in (3 5 8 13) do (
    set /a total+=%%I >nul
)
echo Suma: !total!
endlocal

REM Salida esperada:
REM   Suma: 29
