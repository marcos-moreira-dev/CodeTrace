# Proxy conserva la interfaz del servicio y controla el acceso antes de delegar.
# Ejecutar: python proxy_inventario.py

class Inventario:
    def consultar(self):
        return "12 productos"

class InventarioProtegido:
    def __init__(self, servicio, autorizado):
        self.servicio = servicio
        self.autorizado = autorizado
    def consultar(self):
        if not self.autorizado:
            return "Acceso denegado"
        return self.servicio.consultar()

inventario = Inventario()
print(InventarioProtegido(inventario, False).consultar())
print(InventarioProtegido(inventario, True).consultar())

# Salida esperada:
# Acceso denegado
# 12 productos
