# La subclase reutiliza los datos y cuenta elementos
# por categoría para comprobar una condición.
# Ejecutar: python grupo_misma_categoria.py

class Coleccion:
    def __init__(self, piezas):
        self.piezas = piezas

class Lote(Coleccion):
    def tiene_cinco_del_mismo_tipo(self):
        conteos = {}
        for tipo, numero in self.piezas:
            conteos[tipo] = conteos.get(tipo, 0) + 1
        for n in conteos.values():
            if n >= 5:
                return True
        return False

print(Lote([("rojo", i) for i in range(5)]).tiene_cinco_del_mismo_tipo())
print(Lote([("rojo", 1), ("azul", 2)]).tiene_cinco_del_mismo_tipo())

# Salida esperada:
# True
# False
