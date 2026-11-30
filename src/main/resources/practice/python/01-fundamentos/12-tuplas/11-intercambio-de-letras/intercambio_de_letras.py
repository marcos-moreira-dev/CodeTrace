# Dos palabras forman un par de transposición si difieren en dos posiciones y
# sus letras se intercambian.
# Ejecutar: python intercambio_de_letras.py

def transposicion(a, b):
    if len(a) != len(b):
        return False
    diferencias = []
    for x, y in zip(a, b):
        if x != y:
            diferencias.append((x, y))
    return (len(diferencias) == 2 and
            diferencias[0] == diferencias[1][::-1])

print(transposicion("cosa", "soca"))
print(transposicion("cosa", "casa"))

# Salida esperada:
# True
# False
