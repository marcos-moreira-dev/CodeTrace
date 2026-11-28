# super permite invocar un método de la clase base desde la subclase.
# Ejecutar: python super.py

class Animal:
    def __init__(self, nombre):
        self.nombre = nombre

class Caballo(Animal):
    def __init__(self, nombre, edad):
        super().__init__(nombre)
        self.edad = edad

caballo = Caballo("Luna", 5)
print(caballo.nombre, caballo.edad)

# Salida esperada:
# Luna 5
