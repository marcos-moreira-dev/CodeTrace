# Una lista nueva puede reunir solo los elementos que cumplen una condición.
# Ejecutar: python filtrado.py

pares = []
for n in [1, 2, 3, 4]:
    if n % 2 == 0:
        pares.append(n)
print(pares)

# Salida esperada:
# [2, 4]
