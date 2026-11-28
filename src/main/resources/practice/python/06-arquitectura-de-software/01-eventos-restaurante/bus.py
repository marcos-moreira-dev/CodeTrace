# El bus conecta publicadores y suscriptores sin acoplarlos entre sí.

class Bus:
    def __init__(self):
        self.suscriptores = {}

    def suscribir(self, tipo, manejador):
        self.suscriptores.setdefault(tipo, []).append(manejador)

    def publicar(self, evento):
        for manejador in self.suscriptores.get(type(evento), []):
            manejador(evento)
