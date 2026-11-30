# Un atributo de clase se comparte como valor por defecto entre instancias.
# Ejecutar: python atributo_de_clase.py

class Producto:
    moneda = "USD"

print(Producto.moneda)
print(Producto().moneda)

# Salida esperada:
# USD
# USD
