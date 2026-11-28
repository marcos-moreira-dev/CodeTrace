# Filtrar por el valor del contador permite recuperar solo las claves con
# múltiples apariciones.
# Ejecutar: python claves_repetidas.py

def repetidos(frecuencias):
    resultado = []
    for clave, cantidad in frecuencias.items():
        if cantidad > 1:
            resultado.append(clave)
    return resultado

print(repetidos({"a": 3, "b": 1, "c": 2}))

# Salida esperada:
# ['a', 'c']
