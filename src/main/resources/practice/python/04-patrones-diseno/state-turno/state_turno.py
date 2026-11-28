# State delega la transición al objeto que representa el estado actual.
# Ejecutar: python state_turno.py

class Pendiente:
    def avanzar(self):
        return Atendido()
    def nombre(self):
        return "Pendiente"

class Atendido:
    def avanzar(self):
        return self
    def nombre(self):
        return "Atendido"

class Turno:
    def __init__(self):
        self.estado = Pendiente()
    def avanzar(self):
        self.estado = self.estado.avanzar()

turno = Turno()
print(turno.estado.nombre())
turno.avanzar()
print(turno.estado.nombre())

# Salida esperada:
# Pendiente
# Atendido
