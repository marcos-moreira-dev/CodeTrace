# Agrupar antes de buscar una secuencia evita mezclar
# números consecutivos de categorías distintas.
# Ejecutar: python secuencia_por_categoria.py

class Coleccion:
    def __init__(self, piezas):
        self.piezas = piezas

class Lote(Coleccion):
    def consecutivos_del_mismo_tipo(self):
        grupos = {}
        for tipo, numero in self.piezas:
            if tipo not in grupos:
                grupos[tipo] = {}
            grupos[tipo][numero] = True
        for numeros in grupos.values():
            for inicio in numeros:
                longitud = 1
                while inicio + longitud in numeros:
                    longitud += 1
                if longitud >= 5:
                    return True
        return False

print(Lote([("A", i) for i in range(3, 8)]).consecutivos_del_mismo_tipo())
print(Lote([("A", 3), ("A", 4), ("B", 5), ("B", 6), ("B", 7)]).consecutivos_del_mismo_tipo())

# Salida esperada:
# True
# False
