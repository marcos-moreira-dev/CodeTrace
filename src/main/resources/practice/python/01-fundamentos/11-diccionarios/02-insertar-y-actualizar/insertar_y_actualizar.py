# Asignar una clave nueva la inserta; asignar una existente reemplaza su valor.
# Ejecutar: python insertar_y_actualizar.py

stock = {"pan": 5}
stock["leche"] = 3
stock["pan"] = 7
print(stock)

# Salida esperada:
# {'pan': 7, 'leche': 3}
