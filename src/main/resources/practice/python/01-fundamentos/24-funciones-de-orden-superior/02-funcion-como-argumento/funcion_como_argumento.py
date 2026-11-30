# Una función de orden superior recibe otra función o la devuelve.
# Ejecutar: python funcion_como_argumento.py

def doble(n):
    return n * 2

def aplicar(funcion, n):
    return funcion(n)

print(aplicar(doble, 5))

# Salida esperada:
# 10
