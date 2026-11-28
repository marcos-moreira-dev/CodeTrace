# Un acumulador puede sumar la longitud de cada cadena sin concatenarlas.
# Ejecutar: python longitud_total.py

def longitud_total(palabras):
    total = 0
    for palabra in palabras:
        total += len(palabra)
    return total

print(longitud_total(["sol", "luna", "mar"]))

# Salida esperada:
# 10
