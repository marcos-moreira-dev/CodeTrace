# Los parámetros y las variables creadas dentro de una función son locales a ella.
# Ejecutar: python ambito_local.py

def mostrar_total(cantidad):
    total = cantidad * 4
    print(total)

mostrar_total(6)
mostrar_total(3)

# Salida esperada:
# 24
# 12
