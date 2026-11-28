# Auditoría curricular V3

Alcance: ejercicios seleccionados de Nakov, capítulos 1–6 (páginas 108, 135–136, 160–161, 192–193, 208–209, 231–233) y Downey, capítulos 1–7 (secciones de ejercicios). No es una correspondencia exhaustiva; se conservan todos los ejercicios V2. Las referencias aparecen únicamente en este documento.

## Correspondencias nuevas

| Lenguaje | Capítulo.ejercicio | Ruta | Objetivo |
|---|---|---|---|
| python | 1.9.5 | `practica/python/01-fundamentos/01-valores-y-expresiones/10-tiempo-y-ritmo/tiempo_y_ritmo.py` | La división convierte una duración total en tiempo por unidad. |
| python | 2.11.3 | `practica/python/01-fundamentos/02-variables-y-sentencias/06-identidad-trigonometrica/identidad_trigonometrica.py` | La aritmética de coma flotante aproxima las identidades matemáticas. |
| python | 2.11.3 | `practica/python/01-fundamentos/02-variables-y-sentencias/07-volumen-cilindro/volumen_cilindro.py` | Las variables permiten nombrar magnitudes y reutilizarlas en una fórmula. |
| python | 3.11.2 | `practica/python/01-fundamentos/03-funciones/07-alineacion/alineacion.py` | Repetir un espacio permite completar un ancho fijo. |
| python | 3.11.3 | `practica/python/01-fundamentos/03-funciones/08-escalera/escalera.py` | Cada iteración aumenta la cantidad de símbolos impresos. |
| python | 4.11.1–3; adaptación a consola, no geometría de tortuga | `practica/python/01-fundamentos/04-diseno-de-funciones/06-generalizar-marco/generalizar_marco.py` | Una función especializada reutiliza una operación más general. |
| python | 5.14.2; duración fija | `practica/python/01-fundamentos/05-condicionales-y-recursion/09-descomponer-duracion/descomponer_duracion.py` | El cociente y el residuo separan una duración en unidades. |
| python | 5.14.3; admite igualdad | `practica/python/01-fundamentos/05-condicionales-y-recursion/10-alcance-de-tramos/alcance_de_tramos.py` | Un condicional compara cada tramo con la suma de los otros dos. |
| python | 5.14.4 | `practica/python/01-fundamentos/05-condicionales-y-recursion/11-recursion-acumulador/recursion_acumulador.py` | Cada llamada reduce el problema y transporta un resultado parcial. |
| python | 6.12.2 | `practica/python/01-fundamentos/06-valores-de-retorno/07-distancia/distancia.py` | Una función que retorna un valor puede utilizarse en otras expresiones. |
| python | 6.12.3 | `practica/python/01-fundamentos/06-valores-de-retorno/08-intervalo-estricto/intervalo_estricto.py` | Las comparaciones encadenadas excluyen los extremos. |
| python | 6.12.5 | `practica/python/01-fundamentos/06-valores-de-retorno/09-potencia-recursiva/potencia_recursiva.py` | Una potencia positiva se reduce dividiendo por la base hasta llegar a uno. |
| python | 6.12.6; enteros no negativos | `practica/python/01-fundamentos/06-valores-de-retorno/10-mcd-recursivo/mcd_recursivo.py` | El MCD no cambia al sustituir el par por el divisor y el residuo. |
| python | 7.9.2 | `practica/python/01-fundamentos/07-iteracion-y-busqueda/09-caracteres-prohibidos/caracteres_prohibidos.py` | Una búsqueda puede terminar en cuanto encuentra una coincidencia. |
| python | 7.9.3 | `practica/python/01-fundamentos/07-iteracion-y-busqueda/10-alfabeto-permitido/alfabeto_permitido.py` | La validación falla si algún carácter está fuera del alfabeto permitido. |
| python | 7.9.4 | `practica/python/01-fundamentos/07-iteracion-y-busqueda/11-caracteres-obligatorios/caracteres_obligatorios.py` | Para comprobar requisitos se recorre el conjunto requerido, no la palabra. |
| csharp | 1.9 (ejercicio 9 del cap. 1) | `practica/csharp/01-fundamentos/01-primeros-programas/03-raiz-cuadrada/Program.cs` | Math.Sqrt calcula la raíz cuadrada de un número no negativo. |
| csharp | 2.3 | `practica/csharp/01-fundamentos/02-tipos-y-variables/09-precision-real/Program.cs` | Una tolerancia absoluta permite comparar resultados aproximados. |
| csharp | 2.4 | `practica/csharp/01-fundamentos/02-tipos-y-variables/10-literal-hexadecimal/Program.cs` | El prefijo 0x expresa un entero en base dieciséis. |
| csharp | 2.5 | `practica/csharp/01-fundamentos/02-tipos-y-variables/11-escape-unicode/Program.cs` | Un escape Unicode representa un carácter mediante su código hexadecimal. |
| csharp | 2.9 | `practica/csharp/01-fundamentos/02-tipos-y-variables/12-cadenas-con-comillas/Program.cs` | Las cadenas normales escapan comillas; las verbatim las duplican. |
| csharp | 2.13 | `practica/csharp/01-fundamentos/02-tipos-y-variables/13-intercambiar-variables/Program.cs` | Una variable temporal conserva el valor que se sobrescribirá. |
| csharp | 3.2 | `practica/csharp/01-fundamentos/03-operadores-y-expresiones/08-divisibilidad-compuesta/Program.cs` | El residuo cero indica divisibilidad; && exige ambas condiciones. |
| csharp | 3.3 | `practica/csharp/01-fundamentos/03-operadores-y-expresiones/09-extraer-digito/Program.cs` | La división entera elimina dígitos a la derecha; % 10 extrae el último. |
| csharp | 3.11–12 | `practica/csharp/01-fundamentos/03-operadores-y-expresiones/10-leer-bit/Program.cs` | Desplazar y aplicar una máscara de uno aísla el bit de una posición. |
| csharp | 3.13 | `practica/csharp/01-fundamentos/03-operadores-y-expresiones/11-modificar-bit/Program.cs` | OR activa un bit; AND con la máscara invertida lo desactiva. |
| csharp | 2.7–8 | `practica/csharp/01-fundamentos/04-conversiones-de-tipos/04-conversion-object/Program.cs` | Una referencia object que contiene una cadena puede convertirse a string. |
| csharp | 4.1 | `practica/csharp/01-fundamentos/05-entrada-y-salida/05-sumar-entradas/Program.cs` | Parse convierte texto de consola en enteros antes de operar. |
| csharp | 5.1 | `practica/csharp/01-fundamentos/06-condicionales/07-intercambio-condicional/Program.cs` | Un intercambio condicionado deja los valores en orden ascendente. |
| csharp | 5.2; variante con XOR | `practica/csharp/01-fundamentos/06-condicionales/08-signo-producto/Program.cs` | Una cantidad impar de factores negativos produce un producto negativo. |
| csharp | 6.5 | `practica/csharp/01-fundamentos/07-bucles/09-suma-fibonacci/Program.cs` | Dos variables conservan términos consecutivos de la sucesión. |
| csharp | 6.6 | `practica/csharp/01-fundamentos/07-bucles/10-cociente-factoriales/Program.cs` | En el cociente de factoriales se cancelan los factores comunes. |
| csharp | 6.4 | `practica/csharp/01-fundamentos/07-bucles/11-combinaciones-anidadas/Program.cs` | Cada iteración exterior recorre todas las opciones interiores. |

## Pendientes explícitos

- C#: variantes de tipos enteros, entradas inválidas, formato de columnas, ecuación cuadrática, ejercicios avanzados de bits, series, sistemas numéricos y matrices; no se afirma cobertura exhaustiva.
- Python: errores deliberados, geometría recursiva, Ackermann, doctest, composición de validadores y restantes ejercicios de capítulos 8–18. Los ejemplos de geometría en consola no sustituyen toda la experiencia gráfica.
- No se añaden patrones de diseño. No se ha modificado GitHub. C# sin SDK: revisión estática únicamente.
