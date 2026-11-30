# La aplicación depende de la entidad y el contrato; desconoce la implementación externa.

from entidad import Orden
from puerto import Repositorio

class Registrar:
    def __init__(self, repo: Repositorio):
        self.repo = repo
    def ejecutar(self, kilos):
        orden = Orden(kilos)
        total = orden.total()
        self.repo.guardar(orden)
        return total
