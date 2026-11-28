# Una búsqueda puede terminar en cuanto encuentra una coincidencia.
# Ejecutar: python caracteres_prohibidos.py

def sin_prohibidos(texto, prohibidos):
    for letra in texto:
        if letra in prohibidos:
            return False
    return True

print(sin_prohibidos("casa", "xyz"))
print(sin_prohibidos("casa", "ae"))
print(sin_prohibidos("", "ae"))

# Salida esperada:
# True
# False
# True
