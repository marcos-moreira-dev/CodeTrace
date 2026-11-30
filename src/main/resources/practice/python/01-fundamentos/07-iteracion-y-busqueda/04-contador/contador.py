# Un contador aumenta solo cuando se cumple la condición que interesa.
# Ejecutar: python contador.py

pares = 0
for n in range(1, 10):
    if n % 2 == 0:
        pares += 1
print(pares)

# Salida esperada:
# 4
