# El cliente registra suscripciones y conecta los componentes. El bus es síncrono y en memoria.
# python main.py

from bus import Bus
from cocina import Cocina
from evento import PedidoListo
from mostrador import avisar

bus = Bus()
bus.suscribir(PedidoListo, avisar)
Cocina(bus).terminar(7)

# Salida esperada:
# Retirar pedido 7
