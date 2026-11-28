# Una expresión regular puede combinar longitud, posiciones fijas y letras
# excluidas.
# Ejecutar: python filtrar_palabras.py

import re

palabras = ["plano", "plato", "plaza", "plomo", "pluma"]
patron = r"pl[^t][^t]o"
for palabra in palabras:
    if re.fullmatch(patron, palabra):
        print(palabra)

# Salida esperada:
# plano
# plomo
