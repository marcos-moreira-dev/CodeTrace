# Normalizar y separar texto permite contar palabras sin distinguir mayúsculas.
# Ejecutar: python tokenizacion.py

texto = "Pan pan LECHE"
frecuencias = {}
for palabra in texto.lower().split():
    frecuencias[palabra] = frecuencias.get(palabra, 0) + 1
print(frecuencias)

# Salida esperada:
# {'pan': 2, 'leche': 1}
