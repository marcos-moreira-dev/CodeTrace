# Una subclase hereda los atributos y métodos de su clase base.
# Ejecutar: python herencia.py

class Animal:
    def respirar(self):
        return "Respirando"

class Caballo(Animal):
    pass

print(Caballo().respirar())

# Salida esperada:
# Respirando
