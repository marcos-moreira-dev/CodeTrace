# findall devuelve todas las coincidencias no superpuestas.
# Ejecutar: python findall.py

import re

print(re.findall(r"[0-9]+", "3 panes y 12 huevos"))

# Salida esperada:
# ['3', '12']
