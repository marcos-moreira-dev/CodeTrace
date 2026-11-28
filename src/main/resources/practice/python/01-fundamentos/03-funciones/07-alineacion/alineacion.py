# Repetir un espacio permite completar un ancho fijo.
# Ejecutar: python alineacion.py

def alinear(texto, ancho):
    print(" " * (ancho - len(texto)) + texto)

alinear("Sol", 8)
alinear("Luna", 8)

# Salida esperada:
#      Sol
#     Luna
