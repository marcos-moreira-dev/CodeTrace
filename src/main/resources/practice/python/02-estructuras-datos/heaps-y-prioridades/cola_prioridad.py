# CodeTrace | Referencia: Python 3.12
# Ejecutar: python -B main.py
# Desde la carpeta del ejercicio, en una copia.

"""Cola de prioridad que usa heapq con desempate determinista.

Las tuplas (prioridad, secuencia, tarea) ordenan primero por número;
cuando hay empate, se utiliza el contador de llegada. Encolar y
extraer cuestan O(log n), la memoria crece con las tareas pendientes.
"""
from heapq import heappush, heappop
from itertools import count


class ColaPrioridad:
    # Cada tarea recibe una secuencia única para desempatar prioridades iguales.
    def __init__(self) -> None:
        self._consecutivo = count()
        self._pendientes: list[tuple[int, int, str]] = []

    # Inserta en el heap; la secuencia conserva el orden de llegada en los empates.
    def encolar(self, nombre: str, prioridad: int) -> None:
        heappush(self._pendientes, (prioridad, next(self._consecutivo), nombre))

    # Retira la tarea con menor prioridad numérica; falla si no hay pendientes.
    def extraer(self) -> str:
        if not self._pendientes:
            raise IndexError("Cola vacía")
        return heappop(self._pendientes)[2]

    # Permite consultar si quedan tareas sin retirarlas.
    def vacia(self) -> bool:
        return not self._pendientes

# Salida esperada:
#   ['factura', 'correo', 'informe']
