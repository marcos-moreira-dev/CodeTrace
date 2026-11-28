# Un objeto compuesto puede devolver un punto nuevo
# calculado a partir de su esquina y dimensiones.
# Ejecutar: python centro_rectangulo.py

class Punto:
    def __init__(self, x, y):
        self.x = x
        self.y = y

class Rectangulo:
    def __init__(self, esquina, ancho, alto):
        self.esquina = esquina
        self.ancho = ancho
        self.alto = alto

    def centro(self):
        return Punto(self.esquina.x + self.ancho / 2,
                     self.esquina.y + self.alto / 2)

centro = Rectangulo(Punto(4, 6), 10, 8).centro()
print(centro.x, centro.y)

# Salida esperada:
# 9.0 10.0
