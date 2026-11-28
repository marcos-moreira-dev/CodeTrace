# Auditoría curricular V7

Ejemplos originales, con adaptación documentada de objetivos del libro; no son transcripciones ni equivalentes completos cuando se indican simplificaciones.

| Ruta | Referencia curricular | Verificación |
|---|---|---|
| `practica/csharp/01-fundamentos/22-colecciones-estandar/12-lista-ordenada/Program.cs` | Nakov 16.3, p. 676; datos fijos | revisión estática; SDK ausente |
| `practica/csharp/01-fundamentos/22-colecciones-estandar/13-racha-en-lista/Program.cs` | Nakov 16.4, p. 676 | revisión estática; SDK ausente |
| `practica/csharp/02-estructuras-datos/arboles/03-sumas-por-nivel/Program.cs` | Nakov 17.4, p. 722 | revisión estática; SDK ausente |
| `practica/csharp/02-estructuras-datos/arboles/04-tamano-subarbol/Program.cs` | Nakov 17.2, p. 722 | revisión estática; SDK ausente |
| `practica/csharp/03-algoritmos/grafos/02-ciclo-no-dirigido/Program.cs` | Nakov 17.8, p. 722; grafo simple no dirigido | revisión estática; SDK ausente |
| `practica/csharp/03-algoritmos/grafos/03-dfs-recursivo/Program.cs` | Nakov 17.9, p. 722 | revisión estática; SDK ausente |
| `practica/csharp/01-fundamentos/27-linq/09-subcadena-extension/Program.cs` | Nakov 22.1, p. 933 | revisión estática; SDK ausente |
| `practica/csharp/01-fundamentos/27-linq/10-suma-extension/Program.cs` | Nakov 22.2, p. 933; versión para enteros | revisión estática; SDK ausente |
| `practica/csharp/01-fundamentos/27-linq/11-extremos-extension/Program.cs` | Nakov 22.2, p. 933; extremos en una pasada | revisión estática; SDK ausente |
| `practica/csharp/03-algoritmos/teoria-numeros/01-criba/Program.cs` | Nakov 25.2, p. 1069; criba aislada antes de la matriz | revisión estática; SDK ausente |
| `practica/csharp/01-fundamentos/09-matrices/07-espiral/Program.cs` | Nakov 26.1, p. 1117; tamaño fijo | revisión estática; SDK ausente |
| `practica/csharp/01-fundamentos/15-cadenas-de-texto/13-contar-frases-solapadas/Program.cs` | Nakov 26.2, p. 1118; núcleo de búsqueda en memoria | revisión estática; SDK ausente |
| `practica/csharp/01-fundamentos/12-recursividad/06-variaciones-con-repeticion/Program.cs` | Nakov 10.2, pp. 378–379 | revisión estática; SDK ausente |
| `practica/csharp/01-fundamentos/12-recursividad/07-combinaciones-con-repeticion/Program.cs` | Nakov 10.3, pp. 378–379 | revisión estática; SDK ausente |
| `practica/python/01-fundamentos/19-clases-y-objetos/06-centro-rectangulo/centro_rectangulo.py` | Downey 16.10.4, pp. 282–283 | ejecución por consola; salida exacta |
| `practica/python/01-fundamentos/20-herencia/07-grupo-misma-categoria/grupo_misma_categoria.py` | Downey 17.12.3, pp. 304–306; variante de piezas | ejecución por consola; salida exacta |
| `practica/python/01-fundamentos/20-herencia/08-secuencia-consecutiva/secuencia_consecutiva.py` | Downey 17.12.4, p. 306; variante sin caso especial del as | ejecución por consola; salida exacta |
| `practica/python/01-fundamentos/20-herencia/09-secuencia-por-categoria/secuencia_por_categoria.py` | Downey 17.12.5, p. 307; variante de piezas | ejecución por consola; salida exacta |
| `practica/python/01-fundamentos/20-herencia/10-pares-y-triples/pares_y_triples.py` | Downey 17.12.6–7, pp. 308–309; grupos de valores | ejecución por consola; salida exacta |

## Correcciones de compatibilidad

- `pathlib.py` → `rutas_pathlib.py`: evita ocultar un módulo de la biblioteca estándar de Python. Se ejecutó por consola y se corrigió el comando en el comentario.
- `unittest.py` → `prueba_unittest.py`: evita ocultar un módulo de la biblioteca estándar de Python. Se ejecutó por consola y se corrigió el comando en el comentario.

## Verificación acumulativa

- 178/178 programas Python: ejecución con runpy en proceso compartido, carpeta temporal propia por ejercicio y comparación de stdout con salida esperada. Este método no aísla todos los módulos importados; no sustituye una prueba individual por consola.
- 7/7 ejecuciones independientes por consola: cinco nuevas incorporaciones y dos archivos renombrados.
- 206/206 archivos de proyecto C#: XML válido, objetivo net8.0. No se compiló ningún programa C# en esta entrega.
- El catálogo interno de CodeTrace y GitHub no se han modificado.
- No hay cobertura exhaustiva de todos los ejercicios de los libros. No se incluyeron patrones de diseño ni arquitecturas.
