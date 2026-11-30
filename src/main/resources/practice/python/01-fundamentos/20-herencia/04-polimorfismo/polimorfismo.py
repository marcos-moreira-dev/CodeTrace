# Objetos distintos pueden responder a la misma operación con resultados diferentes.
# Ejecutar: python polimorfismo.py

class Perro:
    def sonido(self):
        return "Guau"

class Gato:
    def sonido(self):
        return "Miau"

for animal in [Perro(), Gato()]:
    print(animal.sonido())

# Salida esperada:
# Guau
# Miau
