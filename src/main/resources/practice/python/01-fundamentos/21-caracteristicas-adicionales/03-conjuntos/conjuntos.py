# Un conjunto conserva elementos únicos y permite operaciones de pertenencia.
# Ejecutar: python conjuntos.py

a = {1, 2, 3}
b = {3, 4}
print(sorted(a & b))
print(sorted(a | b))

# Salida esperada:
# [3]
# [1, 2, 3, 4]
