# yield entrega un valor y suspende la ejecución hasta la siguiente solicitud.
# Ejecutar: python yield.py

def contar():
    yield 1
    yield 2

for numero in contar():
    print(numero)

# Salida esperada:
# 1
# 2
