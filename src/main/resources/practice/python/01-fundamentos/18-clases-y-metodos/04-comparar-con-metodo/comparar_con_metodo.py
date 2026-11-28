# self es la instancia que recibe la llamada;
# otra instancia puede pasar como argumento.
# Ejecutar: python comparar_con_metodo.py

class Marca:
    def __init__(self, hora, minuto):
        self.hora = hora
        self.minuto = minuto

    def total(self):
        return self.hora * 60 + self.minuto

    def posterior(self, otra):
        return self.total() > otra.total()

print(Marca(9, 5).posterior(Marca(8, 50)))

# Salida esperada:
# True
