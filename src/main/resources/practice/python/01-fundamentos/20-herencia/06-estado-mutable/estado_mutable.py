# Un argumento predeterminado mutable se comparte entre llamadas.
# Con None se crea una lista independiente para cada objeto.
# Ejecutar: python estado_mutable.py

class Caja:
    def __init__(self, objetos=None):
        self.objetos = [] if objetos is None else list(objetos)

primera = Caja()
segunda = Caja()
primera.objetos.append("llave")
print(primera.objetos)
print(segunda.objetos)

# Salida esperada:
# ['llave']
# []
