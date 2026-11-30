# Al combinar contadores, get aporta cero cuando una clave todavía no existe.
# Ejecutar: python combinar_frecuencias.py

def combinar(a, b):
    resultado = a.copy()
    for clave, cantidad in b.items():
        resultado[clave] = resultado.get(clave, 0) + cantidad
    return resultado

print(combinar({"x": 2, "y": 1}, {"x": 3, "z": 4}))

# Salida esperada:
# {'x': 5, 'y': 1, 'z': 4}
