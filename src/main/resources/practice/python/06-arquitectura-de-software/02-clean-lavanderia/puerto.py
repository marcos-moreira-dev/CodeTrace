# El caso de uso define el contrato que requiere para guardar órdenes.

from typing import Protocol
from entidad import Orden

class Repositorio(Protocol):
    def guardar(self, orden: Orden) -> None: ...
