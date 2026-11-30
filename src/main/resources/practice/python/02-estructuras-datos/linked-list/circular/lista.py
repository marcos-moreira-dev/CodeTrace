# CodeTrace | Referencia: Python 3.12
# Ejecutar: python -B main.py
# Comandos desde la carpeta del ejercicio, en una copia.

"""Lista circular simple: la cola apunta de vuelta a la cabeza.

La terminación del recorrido no puede depender de encontrar None,
sino de la cantidad de nodos. Insertar/rotar O(1), recorrer O(n).
"""
from __future__ import annotations
from dataclasses import dataclass
from typing import Generic, TypeVar
T = TypeVar("T")

@dataclass
# Nodo que conserva el dato y el enlace al siguiente elemento.
class Nodo(Generic[T]):
    dato: T
    siguiente: Nodo[T] | None = None

# Mantiene el último nodo como acceso al anillo; su siguiente es la cabeza.
class ListaCircular(Generic[T]):
    # Representa el anillo vacío con último nulo y cantidad cero.
    def __init__(self) -> None:
        self.ultimo: Nodo[T] | None = None
        self.cantidad = 0

    # Inserta al final en O(1) sin romper el enlace de retorno a la cabeza.
    def agregar(self, dato: T) -> None:
        n = Nodo(dato)
        # El primer nodo se enlaza consigo mismo; en los demás casos se conserva la cabeza.
        if self.ultimo is None:
            n.siguiente = n
        else:
            n.siguiente = self.ultimo.siguiente
            self.ultimo.siguiente = n
        self.ultimo = n
        self.cantidad += 1

    # Adelanta el último para cambiar el inicio lógico en O(1), sin mover nodos.
    def rotar(self) -> None:
        if self.ultimo is not None:
            self.ultimo = self.ultimo.siguiente

    # Visita exactamente la cantidad de nodos para no recorrer el ciclo indefinidamente.
    def valores(self) -> list[T]:
        r: list[T] = []
        if self.ultimo is None:
            return r
        actual = self.ultimo.siguiente
        for _ in range(self.cantidad):
            assert actual is not None
            r.append(actual.dato)
            actual = actual.siguiente
        return r

# Salida esperada:
#   ['Luis', 'Mia', 'Ana']
