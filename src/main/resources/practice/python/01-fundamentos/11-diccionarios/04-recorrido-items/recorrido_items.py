# items permite recorrer simultáneamente las claves y los valores.
# Ejecutar: python recorrido_items.py

stock = {"pan": 5, "leche": 3}
for producto, cantidad in stock.items():
    print(producto, cantidad)

# Salida esperada:
# pan 5
# leche 3
