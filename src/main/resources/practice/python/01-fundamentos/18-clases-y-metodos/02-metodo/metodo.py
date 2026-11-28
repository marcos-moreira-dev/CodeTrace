# self referencia la instancia que recibe la llamada al método.
# Ejecutar: python metodo.py

class Contador:
    def __init__(self):
        self.valor = 0

    def aumentar(self):
        self.valor += 1

contador = Contador()
contador.aumentar()
print(contador.valor)

# Salida esperada:
# 1
