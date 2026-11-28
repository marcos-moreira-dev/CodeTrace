# __str__ define la representación legible de un objeto.
# Ejecutar: python str.py

class Producto:
    def __init__(self, nombre):
        self.nombre = nombre

    def __str__(self):
        return self.nombre

print(Producto("Pera"))

# Salida esperada:
# Pera
