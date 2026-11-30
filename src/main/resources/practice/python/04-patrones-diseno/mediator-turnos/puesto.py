from central import Central

class Puesto:
    def __init__(self, nombre: str, central: Central):
        self.nombre = nombre
        self.central = central
        central.registrar(nombre, self)

    def llamar(self, destino: str, turno: int) -> bool:
        return self.central.enviar(destino, f"Turno {turno}")

    def recibir(self, mensaje: str) -> None:
        print(f"{self.nombre}: {mensaje}")
