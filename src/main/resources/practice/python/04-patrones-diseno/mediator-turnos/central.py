# La central coordina los participantes; no dependen de sus clases concretas.
from typing import Protocol

class Receptor(Protocol):
    def recibir(self, mensaje: str) -> None: ...

class Central:
    def __init__(self):
        self._receptores: dict[str, Receptor] = {}

    def registrar(self, nombre: str, receptor: Receptor) -> None:
        if nombre in self._receptores:
            raise ValueError("Nombre duplicado")
        self._receptores[nombre] = receptor

    def enviar(self, destino: str, mensaje: str) -> bool:
        receptor = self._receptores.get(destino)
        if receptor is None:
            return False
        receptor.recibir(mensaje)
        return True
