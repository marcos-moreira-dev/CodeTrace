# La cocina publica el hecho cuando termina un pedido.

from evento import PedidoListo

class Cocina:
    def __init__(self, bus):
        self.bus = bus
    def terminar(self, numero):
        self.bus.publicar(PedidoListo(numero))
