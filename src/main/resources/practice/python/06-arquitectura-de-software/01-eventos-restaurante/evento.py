# El evento representa un hecho del dominio; es inmutable.

from dataclasses import dataclass

@dataclass(frozen=True)
class PedidoListo:
    numero: int
