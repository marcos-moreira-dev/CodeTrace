# Una subclase puede redefinir un método heredado con su propio comportamiento.
# Ejecutar: python sobrescritura.py

class Animal:
    def sonido(self):
        return "Sonido"

class Gato(Animal):
    def sonido(self):
        return "Miau"

print(Gato().sonido())

# Salida esperada:
# Miau
