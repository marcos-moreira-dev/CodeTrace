# Auditoría curricular V5

Objetivos seleccionados: Nakov caps. 10–15, ejercicios en pp. 378–380, 410–411, 453–454, 491–494, 610–613 y 636–637; Downey §§12.12–17.12 (pp. 214–216, 234–236, 251–253, 265, 280–284 y 303–310). Ejemplos originales, adaptaciones parciales donde se indica. Sin cobertura exhaustiva.

| Archivo relativo a practica/ | Referencia | Objetivo |
|---|---|---|
| `csharp/01-fundamentos/12-recursividad/04-bucles-recursivos/Program.cs` | Nakov, cap. 10, ej. 1–2 (dos niveles fijos) | Cada nivel recursivo representa un bucle; al llegar al último nivel se imprime la combinación completa. |
| `csharp/01-fundamentos/12-recursividad/05-combinaciones-con-repeticion/Program.cs` | Nakov, cap. 10, ej. 3 | Mantener un mínimo no decreciente evita generar permutaciones de una misma combinación. |
| `csharp/01-fundamentos/13-uso-de-objetos/03-anio-bisiesto/Program.cs` | Nakov, cap. 11, ej. 1 (años fijos) | DateTime.IsLeapYear aplica las reglas del calendario gregoriano. |
| `csharp/01-fundamentos/13-uso-de-objetos/04-dia-de-la-semana/Program.cs` | Nakov, cap. 11, ej. 3 (fecha fija) | DayOfWeek obtiene el día de la semana de una fecha. |
| `csharp/01-fundamentos/14-excepciones/05-raiz-validada/Program.cs` | Nakov, cap. 12, ej. 7 | catch maneja entradas inválidas; finally se ejecuta tanto si hay excepción como si no. |
| `csharp/01-fundamentos/14-excepciones/06-validar-intervalo/Program.cs` | Nakov, cap. 12, ej. 8 (validación aislada, datos fijos) | Un método puede lanzar una excepción cuando su argumento incumple una precondición. |
| `csharp/01-fundamentos/15-cadenas-de-texto/07-invertir-cadena/Program.cs` | Nakov, cap. 13, ej. 2 | Recorrer los índices de derecha a izquierda invierte una cadena de caracteres simples. |
| `csharp/01-fundamentos/15-cadenas-de-texto/08-parentesis-equilibrados/Program.cs` | Nakov, cap. 13, ej. 3 | El contador nunca debe ser negativo y debe terminar en cero. |
| `csharp/01-fundamentos/15-cadenas-de-texto/09-separar-ruta/Program.cs` | Nakov, cap. 13, ej. 4 | La barra invertida se escribe como \\ en un literal de carácter ordinario. |
| `csharp/01-fundamentos/15-cadenas-de-texto/10-contar-subcadenas/Program.cs` | Nakov, cap. 13, ej. 5 (búsqueda ordinal solapada) | IndexOf permite buscar desde una posición; avanzar un carácter cuenta coincidencias solapadas. |
| `csharp/01-fundamentos/15-cadenas-de-texto/11-relleno-derecha/Program.cs` | Nakov, cap. 13, ej. 7 (ancho adaptado) | PadRight añade caracteres hasta alcanzar la longitud mínima. |
| `csharp/01-fundamentos/15-cadenas-de-texto/12-escapes-unicode/Program.cs` | Nakov, cap. 13, ej. 8 | Cada char de C# es una unidad UTF-16; X4 la representa con cuatro dígitos hexadecimales. |
| `csharp/01-fundamentos/16-clases-y-constructores/04-constructores-sobrecargados/Program.cs` | Nakov, cap. 14, ej. 1–2 (dominio original) | Los constructores pueden aceptar distintos argumentos; this delega la inicialización a otro constructor. |
| `csharp/01-fundamentos/18-miembros-estaticos/03-contar-instancias/Program.cs` | Nakov, cap. 14, ej. 3 | Un campo static pertenece a la clase y se comparte entre sus instancias. |
| `csharp/01-fundamentos/21-archivos/05-lineas-impares/Program.cs` | Nakov, cap. 15, ej. 1 | El número de línea empieza en uno; el índice del arreglo en cero. |
| `csharp/01-fundamentos/21-archivos/06-unir-archivos/Program.cs` | Nakov, cap. 15, ej. 2 | Leer dos archivos y escribir sus contenidos concatenados conserva el orden de las fuentes. |
| `csharp/01-fundamentos/21-archivos/07-numerar-lineas/Program.cs` | Nakov, cap. 15, ej. 3 | El índice más uno permite numerar líneas desde uno. |
| `csharp/01-fundamentos/21-archivos/08-comparar-lineas/Program.cs` | Nakov, cap. 15, ej. 4 | La comparación por posición cuenta coincidencias en archivos de igual número de líneas. |
| `python/01-fundamentos/13-analisis-de-texto/03-frecuencia-trigramas/frecuencia_trigramas.py` | Downey, §12.12.2 (corpus original) | Una tupla de tres palabras identifica una secuencia; el diccionario acumula su frecuencia. |
| `python/01-fundamentos/14-generacion-de-texto/03-mapa-de-sucesores/mapa_de_sucesores.py` | Downey, §12.12.3 | Un par de palabras sirve de clave para almacenar todos los sucesores observados. |
| `python/01-fundamentos/14-generacion-de-texto/04-generar-con-pares/generar_con_pares.py` | Downey, §12.12.4 (transiciones únicas para salida estable) | Cada palabra generada desplaza la ventana: el segundo componente del par pasa a ser el primero. |
| `python/01-fundamentos/15-archivos-y-directorios/05-reemplazar-en-archivo/reemplazar_en_archivo.py` | Downey, §13.10.2 (cierre explícito, antes de with) | replace crea una cadena nueva; el archivo de destino recibe el texto modificado sin alterar el origen. |
| `python/01-fundamentos/16-bases-de-datos/02-shelve-anagramas/shelve_anagramas.py` | Downey, §13.10.3 | shelve guarda objetos por clave de texto; una lista modificada debe reasignarse para persistir el cambio. |
| `python/01-fundamentos/15-archivos-y-directorios/06-archivos-duplicados/archivos_duplicados.py` | Downey, §13.10.4 (tres archivos locales, SHA-256) | Dos archivos con el mismo resumen son candidatos a duplicados; comparar los bytes confirma la igualdad. |
| `python/01-fundamentos/17-clases-y-funciones/03-duracion-entre-objetos/duracion_entre_objetos.py` | Downey, §14.11.2 (duraciones en minutos y segundos) | Una función externa puede leer atributos de dos objetos sin modificar su estado. |
| `python/01-fundamentos/17-clases-y-funciones/04-comparar-objetos/comparar_objetos.py` | Downey, §14.11.3 | Comparar una representación numérica de los atributos permite decidir el orden entre dos objetos. |
| `python/01-fundamentos/18-clases-y-metodos/04-comparar-con-metodo/comparar_con_metodo.py` | Downey, §15.10.2 (trasladar funciones a métodos, caso adaptado) | self es la instancia que recibe la llamada; otra instancia puede pasar como argumento. |
| `python/01-fundamentos/19-clases-y-objetos/04-igualdad-sin-orden/igualdad_sin_orden.py` | Downey, §16.10.2 (extremos escalares) | Dos segmentos pueden ser equivalentes aunque sus extremos estén intercambiados. |
| `python/01-fundamentos/19-clases-y-objetos/05-punto-medio/punto_medio.py` | Downey, §16.10.3 (sin dibujo) | Un método puede construir y devolver un objeto nuevo a partir de los atributos de otros objetos. |
| `python/01-fundamentos/20-herencia/05-herencia-y-maximo/herencia_y_maximo.py` | Downey, §17.12.2 (puntuaciones en vez de cartas) | Una subclase reutiliza los atributos de la clase base y añade una operación específica. |
