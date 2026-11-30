# Un diccionario recuerda los elementos vistos y permite detenerse en la primera
# repetición.
# Ejecutar: python detectar_repetidos.py

def hay_repetidos(elementos):
    vistos = {}
    for elemento in elementos:
        if elemento in vistos:
            return True
        vistos[elemento] = True
    return False

print(hay_repetidos("cacao"))
print(hay_repetidos("luz"))

# Salida esperada:
# True
# False
