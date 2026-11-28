# Un diccionario registra los números presentes.
# Se buscan cinco valores consecutivos sin saltos.
# Ejecutar: python secuencia_consecutiva.py

class Coleccion:
    def __init__(self, valores):
        self.valores = valores

class Lote(Coleccion):
    def consecutivos(self):
        numeros = {}
        for valor in self.valores:
            numeros[valor] = True
        for inicio in numeros:
            longitud = 1
            while inicio + longitud in numeros:
                longitud += 1
            if longitud >= 5:
                return True
        return False

print(Lote([8, 5, 6, 7, 9, 9]).consecutivos())
print(Lote([1, 2, 3, 5, 6]).consecutivos())

# Salida esperada:
# True
# False
