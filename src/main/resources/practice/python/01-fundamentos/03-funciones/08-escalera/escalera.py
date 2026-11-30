# Cada iteración aumenta la cantidad de símbolos impresos.
# Ejecutar: python escalera.py

def escalera(simbolo, niveles):
    for nivel in range(1, niveles + 1):
        print(simbolo * nivel)

escalera("+", 4)

# Salida esperada:
# +
# ++
# +++
# ++++
