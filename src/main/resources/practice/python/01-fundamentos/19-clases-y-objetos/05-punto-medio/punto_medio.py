# Un método puede construir y devolver un objeto nuevo
# a partir de los atributos de otros objetos.
# Ejecutar: python punto_medio.py

class Punto:
    def __init__(self, x, y):
        self.x = x
        self.y = y

class Segmento:
    def __init__(self, a, b):
        self.a = a
        self.b = b

    def centro(self):
        return Punto((self.a.x + self.b.x) / 2,
                     (self.a.y + self.b.y) / 2)

medio = Segmento(Punto(2, 4), Punto(8, 10)).centro()
print(medio.x, medio.y)

# Salida esperada:
# 5.0 7.0
