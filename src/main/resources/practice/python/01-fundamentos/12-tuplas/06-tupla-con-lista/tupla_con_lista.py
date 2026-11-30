# La tupla no permite reemplazar sus elementos, pero una lista contenida en ella
# sigue siendo mutable.
# Ejecutar: python tupla_con_lista.py

datos = ("grupo", [2, 4])
datos[1].append(6)
print(datos)

# Salida esperada:
# ('grupo', [2, 4, 6])
