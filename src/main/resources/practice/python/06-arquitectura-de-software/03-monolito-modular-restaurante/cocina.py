# Cocina es dueña de sus órdenes; expone operaciones, no su colección interna.
class Cocina:
    def __init__(self):
        self._ordenes: dict[int, str] = {}

    def registrar(self, numero: int, plato: str) -> None:
        if numero in self._ordenes:
            raise ValueError("Orden duplicada")
        self._ordenes[numero] = plato

    def plato(self, numero: int) -> str:
        return self._ordenes[numero]
