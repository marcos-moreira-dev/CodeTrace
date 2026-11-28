# Cada instancia conserva sus propios atributos de instancia.
# Ejecutar: python estado_independiente.py

class Contador:
    def __init__(self):
        self.valor = 0

a = Contador()
b = Contador()
a.valor += 2
print(a.valor, b.valor)

# Salida esperada:
# 2 0
