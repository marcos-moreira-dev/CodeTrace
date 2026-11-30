# Un diccionario representa existencias y una función concentra la regla de venta.
# Ejecutar: python inventario.py

def vender(stock, producto, cantidad):
    if stock.get(producto, 0) >= cantidad > 0:
        stock[producto] -= cantidad
        return True
    return False

stock = {"pan": 5}
print(vender(stock, "pan", 2))
print(vender(stock, "pan", 4))
print(stock["pan"])

# Salida esperada:
# True
# False
# 3
