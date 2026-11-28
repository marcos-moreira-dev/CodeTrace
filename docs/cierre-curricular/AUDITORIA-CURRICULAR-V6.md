# Auditoría curricular V6

Ejemplos originales, no transcripciones. Referencias por ejercicio fuera del código.

| Ruta | Referencia curricular | Verificación |
|---|---|---|
| `practica/csharp/01-fundamentos/22-colecciones-estandar/06-lista-suma-promedio/Program.cs` | Nakov 16.1, p. 676 | revisión estática; SDK no disponible |
| `practica/csharp/01-fundamentos/22-colecciones-estandar/07-invertir-con-pila/Program.cs` | Nakov 16.2, p. 676 | revisión estática; SDK no disponible |
| `practica/csharp/01-fundamentos/22-colecciones-estandar/08-eliminar-negativos/Program.cs` | Nakov 16.5, p. 676 | revisión estática; SDK no disponible |
| `practica/csharp/01-fundamentos/22-colecciones-estandar/09-frecuencias/Program.cs` | Nakov 18.1, p. 765 | revisión estática; SDK no disponible |
| `practica/csharp/01-fundamentos/22-colecciones-estandar/10-frecuencia-par/Program.cs` | Nakov 16.6 y 18.2, pp. 676, 765 | revisión estática; SDK no disponible |
| `practica/csharp/01-fundamentos/22-colecciones-estandar/11-diccionario-multivalor/Program.cs` | Nakov 18.6 y 19.1, pp. 765, 803 | revisión estática; SDK no disponible |
| `practica/csharp/02-estructuras-datos/arboles/01-contar-hojas/Program.cs` | Nakov 17.3, p. 722 | revisión estática; SDK no disponible |
| `practica/csharp/02-estructuras-datos/arboles/02-ocurrencias/Program.cs` | Nakov 17.1, p. 722 | revisión estática; SDK no disponible |
| `practica/csharp/03-algoritmos/grafos/01-distancia-bfs/Program.cs` | Nakov 17.7, p. 722; variante: distancia en aristas | revisión estática; SDK no disponible |
| `practica/csharp/02-estructuras-datos/colas/01-cola-prioridad/Program.cs` | Nakov 19.2, p. 803; uso de colección estándar moderna | revisión estática; SDK no disponible |
| `practica/csharp/01-fundamentos/23-programacion-orientada-a-objetos/07-comparacion-objetos/Program.cs` | Nakov 20.3, p. 851 | revisión estática; SDK no disponible |
| `practica/csharp/01-fundamentos/23-programacion-orientada-a-objetos/08-jerarquia-y-calculo/Program.cs` | Nakov 20.5, p. 851 | revisión estática; SDK no disponible |
| `practica/csharp/01-fundamentos/24-calidad-de-codigo/03-pruebas-de-limites/Program.cs` | Nakov cap. 21, pruebas y revisión de código; pp. 905, 912 | revisión estática; SDK no disponible |
| `practica/csharp/01-fundamentos/27-linq/05-metodo-extension/Program.cs` | Nakov 22.7, p. 933; versión elemental | revisión estática; SDK no disponible |
| `practica/csharp/01-fundamentos/27-linq/06-consulta-con-rango/Program.cs` | Nakov 22.4, p. 933 | revisión estática; SDK no disponible |
| `practica/csharp/01-fundamentos/27-linq/07-orden-secundario/Program.cs` | Nakov 22.5, p. 933 | revisión estática; SDK no disponible |
| `practica/csharp/01-fundamentos/27-linq/08-lambda-y-consulta/Program.cs` | Nakov 22.6, p. 933 | revisión estática; SDK no disponible |
| `practica/python/01-fundamentos/20-herencia/06-estado-mutable/estado_mutable.py` | Downey 17.12.8, pp. 309–310 | ejecutado; salida exacta V6 |
| `practica/python/01-fundamentos/21-caracteristicas-adicionales/04-all-y-generador/all_y_generador.py` | Downey 18.11.2, p. 332 | ejecutado; salida exacta V6 |
| `practica/python/01-fundamentos/21-caracteristicas-adicionales/05-multiplicidad-counter/multiplicidad_counter.py` | Downey 18.11.3, p. 333 | ejecutado; salida exacta V6 |
| `practica/python/01-fundamentos/21-caracteristicas-adicionales/06-agrupar-defaultdict/agrupar_defaultdict.py` | Downey 18.11.4, pp. 333–334; agrupación por categoría | ejecutado; salida exacta V6 |
| `practica/python/01-fundamentos/21-caracteristicas-adicionales/07-memoizacion-cache/memoizacion_cache.py` | Downey 18.11.5, p. 335; recurrencia equivalente | ejecutado; salida exacta V6 |
| `practica/python/01-fundamentos/21-caracteristicas-adicionales/08-coeficiente-binomial/coeficiente_binomial.py` | Downey 18.11.6, pp. 335–336 | ejecutado; salida exacta V6 |
| `practica/python/01-fundamentos/21-caracteristicas-adicionales/09-join-generador/join_generador.py` | Downey 18.11.7, p. 336 | ejecutado; salida exacta V6 |
| `practica/python/01-fundamentos/29-pruebas/02-doctest/prueba_docstring.py` | Downey cap. 6 y 18, pruebas con doctest | ejecutado; salida exacta V6 |

## Límites
No se ha cubierto la totalidad de los ejercicios. Las variantes de biblioteca estándar no equivalen a implementar las estructuras desde cero. C# no compilado.

La primera prueba detectó que el nombre doctest.py ocultaba al módulo estándar. Se renombró a prueba_docstring.py y se comprobó la salida.
