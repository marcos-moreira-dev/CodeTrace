# Una tupla de tres palabras identifica una secuencia;
# el diccionario acumula su frecuencia.
# Ejecutar: python frecuencia_trigramas.py

palabras = "sale el sol sale el sol".split()
frecuencias = {}
for i in range(len(palabras) - 2):
    grupo = tuple(palabras[i:i + 3])
    frecuencias[grupo] = frecuencias.get(grupo, 0) + 1
print(frecuencias[("sale", "el", "sol")])

# Salida esperada:
# 2
