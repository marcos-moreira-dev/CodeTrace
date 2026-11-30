# El resultado de una función puede convertirse en argumento de otra.
# Ejecutar: python composicion_de_resultados.py

def doble(n):
    return n * 2

def cuadrado(n):
    return n * n

print(cuadrado(doble(3)))

# Salida esperada:
# 36
