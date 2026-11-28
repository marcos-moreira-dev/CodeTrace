# Las comparaciones encadenadas excluyen los extremos.
# Ejecutar: python intervalo_estricto.py

def interior(a, valor, b):
    return a < valor < b or b < valor < a

print(interior(2, 4, 9))
print(interior(9, 4, 2))
print(interior(2, 2, 9))

# Salida esperada:
# True
# True
# False
