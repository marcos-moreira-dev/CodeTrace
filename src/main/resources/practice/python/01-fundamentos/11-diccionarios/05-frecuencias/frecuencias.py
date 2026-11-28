# Un diccionario de frecuencias acumula una cuenta por cada elemento.
# Ejecutar: python frecuencias.py

frecuencias = {}
for letra in "cacao":
    frecuencias[letra] = frecuencias.get(letra, 0) + 1
print(frecuencias)

# Salida esperada:
# {'c': 2, 'a': 2, 'o': 1}
