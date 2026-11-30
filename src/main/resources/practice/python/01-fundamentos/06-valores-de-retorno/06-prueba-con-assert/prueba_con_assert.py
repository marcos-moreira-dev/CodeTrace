# assert comprueba una condición y lanza AssertionError si es falsa.
# Ejecutar: python prueba_con_assert.py

def triple(n):
    return 3 * n

assert triple(0) == 0
assert triple(-2) == -6
print("Pruebas correctas")

# Salida esperada:
# Pruebas correctas
