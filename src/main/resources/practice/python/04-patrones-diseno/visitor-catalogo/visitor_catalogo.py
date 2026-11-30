# Visitor separa una operación de los tipos visitados; cada elemento selecciona el método correspondiente.
# Ejecutar: python visitor_catalogo.py

class Libro:
    def aceptar(self, visitante):
        return visitante.libro(self)

class Revista:
    def aceptar(self, visitante):
        return visitante.revista(self)

class Tarifa:
    def libro(self, libro):
        return 3
    def revista(self, revista):
        return 1

catalogo = [Libro(), Revista(), Libro()]
print(sum(item.aceptar(Tarifa()) for item in catalogo))

# Salida esperada:
# 7
