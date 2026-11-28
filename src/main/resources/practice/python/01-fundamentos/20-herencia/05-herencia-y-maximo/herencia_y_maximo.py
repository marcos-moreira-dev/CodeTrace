# Una subclase reutiliza los atributos de la clase base
# y añade una operación específica.
# Ejecutar: python herencia_y_maximo.py

class Coleccion:
    def __init__(self, valores):
        self.valores = valores

class Ronda(Coleccion):
    def ganador(self):
        return self.valores.index(max(self.valores))

ronda = Ronda([4, 11, 7])
print(ronda.ganador())

# Salida esperada:
# 1
