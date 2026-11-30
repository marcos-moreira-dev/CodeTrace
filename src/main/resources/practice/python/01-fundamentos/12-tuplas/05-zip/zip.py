# zip agrupa posiciones correspondientes de varios iterables.
# Ejecutar: python zip.py

nombres = ["pan", "leche"]
precios = [2, 3]
for nombre, precio in zip(nombres, precios):
    print(nombre, precio)

# Salida esperada:
# pan 2
# leche 3
