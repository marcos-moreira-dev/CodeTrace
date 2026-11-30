# El modo w crea o reemplaza un archivo; with garantiza su cierre.
# Ejecutar: python escritura.py

with open("nota.txt", "w", encoding="utf-8") as archivo:
    archivo.write("Hola")
print("Guardado")

# Salida esperada:
# Guardado
