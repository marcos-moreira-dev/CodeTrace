# La infraestructura satisface el contrato con almacenamiento temporal.

class Memoria:
    def __init__(self):
        self.ordenes = []
    def guardar(self, orden):
        self.ordenes.append(orden)
