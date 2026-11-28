# all devuelve True si todos los valores cumplen la condición.
# La expresión generadora evita construir una lista intermedia.
# Ejecutar: python all_y_generador.py

def sin_prohibidos(codigo, prohibidos):
    return all(c not in prohibidos for c in codigo.lower())

print(sin_prohibidos("LUNA", "xyz"))
print(sin_prohibidos("LUNA", "ae"))

# Salida esperada:
# True
# False
