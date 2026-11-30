# Dos segmentos pueden ser equivalentes aunque
# sus extremos estén intercambiados.
# Ejecutar: python igualdad_sin_orden.py

class Segmento:
    def __init__(self, a, b):
        self.a = a
        self.b = b

    def __eq__(self, otro):
        if not isinstance(otro, Segmento):
            return NotImplemented
        return ((self.a == otro.a and self.b == otro.b) or
                (self.a == otro.b and self.b == otro.a))

print(Segmento(2, 7) == Segmento(7, 2))
print(Segmento(2, 7) == Segmento(2, 8))

# Salida esperada:
# True
# False
