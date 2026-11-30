# El coordinador conecta las APIs públicas en un mismo proceso.
from caja import Caja
from cocina import Cocina

class Restaurante:
    def __init__(self, cocina: Cocina, caja: Caja):
        self.cocina = cocina
        self.caja = caja

    def cobrar_orden(self, numero: int, centavos: int) -> str:
        plato = self.cocina.plato(numero)
        self.caja.cobrar(numero, centavos)
        return plato
