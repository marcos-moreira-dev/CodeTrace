# La entidad mantiene las reglas propias del negocio.

from dataclasses import dataclass

@dataclass
class Orden:
    kilos: int
    def total(self):
        if self.kilos <= 0:
            raise ValueError("Peso invalido")
        return self.kilos * 3
