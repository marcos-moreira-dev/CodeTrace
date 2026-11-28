# Los argumentos nombrados identifican el parámetro sin depender de su posición.
# Ejecutar: python argumentos_nombrados.py

def etiqueta(producto, cantidad):
    print(producto, cantidad)

etiqueta(cantidad=3, producto="Pera")

# Salida esperada:
# Pera 3
