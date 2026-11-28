# CodeTrace | Referencia: Python 3.12
# Universo compartido: Arena Táctica, juego competitivo ficticio por equipos.
# Dominio: Editor del plan de equipo para una ronda del videojuego.
# Patrón command: Encapsular una edición y permitir deshacerla.
# Glosario: Ronda: segmento breve de la partida; deshacer: restaurar el estado anterior.
# Ejecutar: python -B main.py
# Desde la carpeta del ejercicio, en una copia.

"""Command encapsula una petición y su acción inversa.

Editor es el receptor de la modificación. El comando recuerda el
estado anterior y el cliente conserva un historial de comandos
en una pila. No son cadenas de órdenes del sistema operativo.
"""
from typing import Protocol

# Contrato que permite manejar cualquier edición reversible de manera uniforme.
class Comando(Protocol):
    # Aplica la operación encapsulada.
    def ejecutar(self) -> None: ...
    # Revierte una operación previamente ejecutada.
    def deshacer(self) -> None: ...

# Receptor: conserva el texto real de las notas del equipo.
class Editor:
    def __init__(self) -> None: self.texto=""
    # Aplica la edición sin gestionar el historial de comandos.
    def agregar(self, parte: str) -> None: self.texto+=parte

# Comando concreto que conoce el receptor y recuerda la nota anterior.
class AgregarTexto:
    def __init__(self, editor: Editor, parte: str) -> None:
        self.editor=editor
        self.parte=parte
        self.anterior: str | None = None

    # Guarda una instantánea antes de modificar la nota; rechaza una segunda ejecución activa.
    def ejecutar(self) -> None:
        if self.anterior is not None: raise ValueError("Ya ejecutado")
        self.anterior=self.editor.texto
        self.editor.agregar(self.parte)

    # Restaura la instantánea anterior y deja el comando disponible para otra ejecución.
    def deshacer(self) -> None:
        if self.anterior is None: raise ValueError("No ejecutado")
        self.editor.texto=self.anterior
        self.anterior=None

# Salida esperada:
#   Hola
