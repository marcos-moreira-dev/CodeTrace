# Caja posee las cuentas, independientemente del almacenamiento de cocina.
class Caja:
    def __init__(self):
        self._cuentas: dict[int, int] = {}

    def cobrar(self, numero: int, centavos: int) -> None:
        if centavos <= 0 or numero in self._cuentas:
            raise ValueError("Cuenta inválida")
        self._cuentas[numero] = centavos

    def total(self) -> int:
        return sum(self._cuentas.values())
