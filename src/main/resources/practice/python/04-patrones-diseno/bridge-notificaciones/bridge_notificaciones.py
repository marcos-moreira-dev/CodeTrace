# Bridge desacopla una abstracción de su implementación para variar ambas independientemente.
# Ejecutar: python bridge_notificaciones.py

class Consola:
    def enviar(self, texto):
        print(texto)

class Aviso:
    def __init__(self, canal):
        self.canal = canal
    def emitir(self, texto):
        self.canal.enviar(texto)

class AvisoUrgente(Aviso):
    def emitir(self, texto):
        self.canal.enviar("URGENTE: " + texto)

canal = Consola()
Aviso(canal).emitir("Pedido listo")
AvisoUrgente(canal).emitir("Revisar stock")

# Salida esperada:
# Pedido listo
# URGENTE: Revisar stock
