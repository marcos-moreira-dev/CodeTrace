# zip empareja posiciones de secuencias; se cuenta cada par distinto en palabras
# de igual longitud.
# Ejecutar: python distancia_entre_palabras.py

def distancia(a, b):
    total = 0
    for x, y in zip(a, b):
        if x != y:
            total += 1
    return total

print(distancia("casa", "cosa"))
print(distancia("luna", "luna"))

# Salida esperada:
# 1
# 0
