# Recorrer un archivo permite procesar una línea a la vez.
# Ejecutar: python lineas.py

with open("datos.txt", "w", encoding="utf-8") as archivo:
    archivo.write("pan" + chr(10) + "leche")
with open("datos.txt", encoding="utf-8") as archivo:
    for linea in archivo:
        print(linea.strip())

# Salida esperada:
# pan
# leche
