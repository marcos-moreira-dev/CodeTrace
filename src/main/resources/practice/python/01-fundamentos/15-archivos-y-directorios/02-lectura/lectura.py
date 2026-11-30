# read obtiene todo el texto de un archivo abierto en modo lectura.
# Ejecutar: python lectura.py

with open("nota.txt", "w", encoding="utf-8") as archivo:
    archivo.write("Inventario")
with open("nota.txt", encoding="utf-8") as archivo:
    print(archivo.read())

# Salida esperada:
# Inventario
