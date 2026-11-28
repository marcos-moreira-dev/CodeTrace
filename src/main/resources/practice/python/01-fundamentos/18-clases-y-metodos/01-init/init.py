# __init__ inicializa los atributos de una instancia recién creada.
# Ejecutar: python init.py

class Producto:
    def __init__(self, nombre, precio):
        self.nombre = nombre
        self.precio = precio

producto = Producto("Pan", 2)
print(producto.nombre, producto.precio)

# Salida esperada:
# Pan 2
