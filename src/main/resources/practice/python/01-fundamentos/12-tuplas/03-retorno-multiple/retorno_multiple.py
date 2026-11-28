# Una función puede devolver una tupla y el cliente desempaquetarla.
# Ejecutar: python retorno_multiple.py

def extremos(datos):
    return min(datos), max(datos)

menor, mayor = extremos([8, 2, 5])
print(menor, mayor)

# Salida esperada:
# 2 8
