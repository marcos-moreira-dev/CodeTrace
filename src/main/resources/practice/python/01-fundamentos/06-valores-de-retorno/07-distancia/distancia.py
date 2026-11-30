# Una función que retorna un valor puede utilizarse en otras expresiones.
# Ejecutar: python distancia.py

import math

def diagonal(ancho, alto):
    return math.sqrt(ancho**2 + alto**2)

print(diagonal(5, 12))

# Salida esperada:
# 13.0
