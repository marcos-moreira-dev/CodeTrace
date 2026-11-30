# Las anotaciones expresan tipos esperados; Python no los impone automáticamente al llamar.
# Ejecutar: python anotaciones.py

def doble(n: int) -> int:
    return n * 2

print(doble(5))

# Salida esperada:
# 10
