# Counter registra multiplicidades; un conjunto no distingue letras repetidas.
# Ejecutar: python multiplicidad_counter.py

from collections import Counter

def se_puede_formar(fichas, palabra):
    disponibles = Counter(fichas)
    necesarias = Counter(palabra)
    return all(disponibles[c] >= cantidad for c, cantidad in necesarias.items())

print(se_puede_formar("ramo", "amor"))
print(se_puede_formar("ramo", "rama"))

# Salida esperada:
# True
# False
