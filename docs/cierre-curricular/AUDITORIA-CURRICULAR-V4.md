# Auditoría curricular V4

Fuentes: Nakov, capítulos 7–9 (pp. 257–259, 289–290, 347–348); Downey, capítulos 8–11 (pp. 133–135, 150–154, 168–172, 188–194).

Equivalentes originales de objetivos seleccionados, no traducciones ni reproducciones de enunciados. Los datos fijos sustituyen algunas entradas de consola para aislar el concepto. No se certifica cobertura exhaustiva.

| Archivo relativo a practica/ | Referencia | Objetivo |
|---|---|---|
| `csharp/01-fundamentos/08-arreglos/08-inicializacion-por-indice/Program.cs` | Nakov, cap. 7, ej. 1 | El índice puede intervenir en la fórmula que inicializa cada posición. |
| `csharp/01-fundamentos/08-arreglos/09-igualdad-elemento-a-elemento/Program.cs` | Nakov, cap. 7, ej. 2 (datos fijos) | Dos arreglos tienen el mismo contenido si coinciden su longitud y sus elementos en orden. |
| `csharp/01-fundamentos/08-arreglos/10-orden-lexicografico/Program.cs` | Nakov, cap. 7, ej. 3 (palabras distintas) | La primera posición diferente decide el orden; si hay un prefijo común, decide la longitud. |
| `csharp/01-fundamentos/08-arreglos/11-racha-igual/Program.cs` | Nakov, cap. 7, ej. 4 | Una racha termina cuando cambia el valor. Se guarda la mejor longitud y su inicio. |
| `csharp/01-fundamentos/08-arreglos/12-racha-creciente/Program.cs` | Nakov, cap. 7, ej. 5 (longitud) | Una secuencia creciente consecutiva se reinicia si el siguiente valor no supera al anterior. |
| `csharp/01-fundamentos/08-arreglos/13-ventana-suma-maxima/Program.cs` | Nakov, cap. 7, ej. 7 (suma, datos fijos) | Se comparan las sumas de todas las ventanas consecutivas de tamaño fijo. |
| `csharp/01-fundamentos/08-arreglos/14-elemento-mas-frecuente/Program.cs` | Nakov, cap. 7, ej. 10 | Contar las apariciones de cada candidato permite elegir el más frecuente sin colecciones adicionales. |
| `csharp/01-fundamentos/09-matrices/04-relleno-por-columnas/Program.cs` | Nakov, cap. 7, ej. 12a (tamaño fijo) | Recorrer primero columnas y luego filas cambia el orden de llenado de una matriz. |
| `csharp/01-fundamentos/09-matrices/05-columnas-alternadas/Program.cs` | Nakov, cap. 7, ej. 12b (tamaño fijo) | Alternar el sentido de recorrido según la paridad de la columna produce un zigzag. |
| `csharp/01-fundamentos/09-matrices/06-submatriz-maxima/Program.cs` | Nakov, cap. 7, ej. 13 (ventana 2×2) | Una ventana rectangular se desplaza solo por posiciones donde cabe completa. |
| `csharp/01-fundamentos/10-sistemas-numericos/05-decimal-a-binario-manual/Program.cs` | Nakov, cap. 8, ej. 4 | Los restos de divisiones sucesivas por dos forman los dígitos binarios en orden inverso. |
| `csharp/01-fundamentos/10-sistemas-numericos/06-binario-a-decimal-horner/Program.cs` | Nakov, cap. 8, ej. 5 y 10 (entrada válida) | Multiplicar el acumulador por la base y sumar el nuevo dígito evalúa la representación posicional. |
| `csharp/01-fundamentos/10-sistemas-numericos/07-decimal-a-hexadecimal-manual/Program.cs` | Nakov, cap. 8, ej. 6 | En base dieciséis, los restos de 10 a 15 se representan con las letras A a F. |
| `csharp/01-fundamentos/10-sistemas-numericos/08-hexadecimal-a-decimal-manual/Program.cs` | Nakov, cap. 8, ej. 7 (entrada válida) | Cada símbolo hexadecimal aporta su índice en el alfabeto de dígitos de base dieciséis. |
| `csharp/01-fundamentos/10-sistemas-numericos/09-hexadecimal-a-binario/Program.cs` | Nakov, cap. 8, ej. 8 | Cada dígito hexadecimal equivale a cuatro bits, incluso si empieza por cero. |
| `csharp/01-fundamentos/11-metodos/12-maximo-de-tres/Program.cs` | Nakov, cap. 9, ej. 2 (casos fijos) | Componer llamadas a un método permite reutilizar una operación de dos argumentos. |
| `csharp/01-fundamentos/11-metodos/13-contar-apariciones/Program.cs` | Nakov, cap. 9, ej. 4 | Un método de conteo recorre la colección y devuelve el total de coincidencias. |
| `csharp/01-fundamentos/11-metodos/14-pico-local/Program.cs` | Nakov, cap. 9, ej. 5 | Un pico interior debe superar a ambos vecinos; los extremos no tienen dos vecinos. |
| `csharp/01-fundamentos/11-metodos/15-primer-pico/Program.cs` | Nakov, cap. 9, ej. 6 | Devolver desde un bucle detiene la búsqueda en la primera coincidencia; -1 indica ausencia. |
| `csharp/01-fundamentos/11-metodos/16-invertir-digitos/Program.cs` | Nakov, cap. 9, ej. 7 (entero positivo, sin desbordamiento) | El resto obtiene el último dígito y la división entera lo elimina; se repite hasta agotar el número. |
| `python/01-fundamentos/09-expresiones-regulares/05-filtrar-palabras/filtrar_palabras.py` | Downey, §8.12.3–4 (lista pequeña, restricciones originales) | Una expresión regular puede combinar longitud, posiciones fijas y letras excluidas. |
| `python/01-fundamentos/09-expresiones-regulares/06-variantes-de-palabra/variantes_de_palabra.py` | Downey, §8.12.5 (corpus y variantes originales) | Los grupos alternativos permiten contar variantes de una palabra sin incluir coincidencias parciales. |
| `python/01-fundamentos/10-listas/11-anagramas/anagramas.py` | Downey, §9.15.2 | Ordenar las letras conserva sus multiplicidades; dos palabras son anagramas si los resultados coinciden. |
| `python/01-fundamentos/10-listas/12-palindromo/palindromo.py` | Downey, §9.15.3 | Una secuencia es palíndroma si coincide con su versión invertida. |
| `python/01-fundamentos/10-listas/13-invertir-palabras/invertir_palabras.py` | Downey, §9.15.4 | split separa palabras, reverse invierte la lista y join reconstruye la frase. |
| `python/01-fundamentos/10-listas/14-longitud-total/longitud_total.py` | Downey, §9.15.5 | Un acumulador puede sumar la longitud de cada cadena sin concatenarlas. |
| `python/01-fundamentos/11-diccionarios/07-detectar-repetidos/detectar_repetidos.py` | Downey, §10.11.3 | Un diccionario recuerda los elementos vistos y permite detenerse en la primera repetición. |
| `python/01-fundamentos/11-diccionarios/08-claves-repetidas/claves_repetidas.py` | Downey, §10.11.4 | Filtrar por el valor del contador permite recuperar solo las claves con múltiples apariciones. |
| `python/01-fundamentos/11-diccionarios/09-combinar-frecuencias/combinar_frecuencias.py` | Downey, §10.11.5 | Al combinar contadores, get aporta cero cuando una clave todavía no existe. |
| `python/01-fundamentos/11-diccionarios/10-letras-alternas/letras_alternas.py` | Downey, §10.11.6 | Los segmentos con paso dos separan posiciones pares e impares; un diccionario permite comprobar su pertenencia. |
| `python/01-fundamentos/12-tuplas/06-tupla-con-lista/tupla_con_lista.py` | Downey, §11.11.2 (mutabilidad; error de hash pendiente) | La tupla no permite reemplazar sus elementos, pero una lista contenida en ella sigue siendo mutable. |
| `python/01-fundamentos/12-tuplas/07-clave-compuesta/clave_compuesta.py` | Downey, cap. 11, concepto de claves tupla | Una tupla de enteros puede representar una clave compuesta en un diccionario. |
| `python/01-fundamentos/12-tuplas/08-frecuencias-ordenadas/frecuencias_ordenadas.py` | Downey, §11.11.4 (contador ya construido) | Ordenar pares por su segundo elemento permite clasificar frecuencias de mayor a menor. |
| `python/01-fundamentos/12-tuplas/09-agrupar-anagramas/agrupar_anagramas.py` | Downey, §11.11.5 | Una tupla de letras ordenadas sirve como clave común para las palabras que son anagramas. |
| `python/01-fundamentos/12-tuplas/10-distancia-entre-palabras/distancia_entre_palabras.py` | Downey, §11.11.6 (longitud igual) | zip empareja posiciones de secuencias; se cuenta cada par distinto en palabras de igual longitud. |
| `python/01-fundamentos/12-tuplas/11-intercambio-de-letras/intercambio_de_letras.py` | Downey, §11.11.7 (comprobación de un par) | Dos palabras forman un par de transposición si difieren en dos posiciones y sus letras se intercambian. |

## Pendientes

C#: ejercicios de ordenamiento y búsqueda, subsecuencias no contiguas, matrices avanzadas, aritmética de enteros largos y polinomios; restantes ejercicios de capítulos 7–9. Python: lectura parcial de archivos, comprobación de hash de tuplas mutables, rotación de letras, búsqueda global de pares y problemas de reducción de palabras. No se avanzó a patrones.

Pruebas: los 16 Python nuevos ejecutados con salida exacta en directorios temporales; los 137 anteriores conservan el registro V3; C# solo revisión de código/configuración XML y salidas previstas por falta de SDK.
