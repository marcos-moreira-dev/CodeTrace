# El prototipo copia también la colección mutable de ingredientes.
from dataclasses import dataclass, field

@dataclass
class Receta:
    nombre: str
    ingredientes: list[str] = field(default_factory=list)

    def clonar(self):
        return Receta(self.nombre, self.ingredientes.copy())
