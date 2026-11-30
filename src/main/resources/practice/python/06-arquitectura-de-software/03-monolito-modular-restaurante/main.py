# python main.py

# Composición de módulos; no hay red ni procesos separados.
from cocina import Cocina
from caja import Caja
from restaurante import Restaurante
cocina, caja = Cocina(), Caja()
restaurante = Restaurante(cocina, caja)
cocina.registrar(1, "Sopa")
print(restaurante.cobrar_orden(1, 350))
try:
    restaurante.cobrar_orden(1, 350)
except ValueError:
    print("Cobro rechazado")
print(caja.total())

# Salida esperada:
# Sopa
# Cobro rechazado
# 350
