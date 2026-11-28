# La composición permite que un objeto contenga otro objeto.
# Ejecutar: python composicion.py

class Motor:
    def encender(self):
        return "Motor activo"

class Auto:
    def __init__(self):
        self.motor = Motor()

auto = Auto()
print(auto.motor.encender())

# Salida esperada:
# Motor activo
