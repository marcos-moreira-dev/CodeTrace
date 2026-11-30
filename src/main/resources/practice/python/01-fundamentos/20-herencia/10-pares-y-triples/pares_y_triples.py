# Las frecuencias permiten distinguir grupos repetidos.
# Un trío y un par requieren dos valores distintos.
# Ejecutar: python pares_y_triples.py

class Coleccion:
    def __init__(self, valores):
        self.valores = valores

class Lote(Coleccion):
    def frecuencias(self):
        conteos = {}
        for valor in self.valores:
            conteos[valor] = conteos.get(valor, 0) + 1
        return sorted(conteos.values(), reverse=True)

    def tiene_par(self):
        for n in self.frecuencias():
            if n >= 2:
                return True
        return False

    def trio_y_par(self):
        conteos = self.frecuencias()
        return len(conteos) >= 2 and conteos[0] >= 3 and conteos[1] >= 2

print(Lote([4, 4, 9, 9, 9]).trio_y_par())
print(Lote([7, 7, 7, 7, 7]).trio_y_par())
print(Lote([8, 2, 8]).tiene_par())

# Salida esperada:
# True
# False
# True
