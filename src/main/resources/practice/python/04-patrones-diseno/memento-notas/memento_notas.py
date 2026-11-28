# Memento guarda una instantánea del estado para restaurarla sin reconstruir operaciones anteriores.
# Ejecutar: python memento_notas.py

from dataclasses import dataclass

@dataclass(frozen=True)
class Instantanea:
    texto: str

class Nota:
    def __init__(self):
        self.texto = ""
    def guardar(self):
        return Instantanea(self.texto)
    def restaurar(self, estado):
        self.texto = estado.texto

nota = Nota()
nota.texto = "Comprar pan"
anterior = nota.guardar()
nota.texto = "Comprar leche"
nota.restaurar(anterior)
print(nota.texto)

# Salida esperada:
# Comprar pan
