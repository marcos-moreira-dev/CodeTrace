# Una expresión generadora produce sus valores conforme se solicitan.
# Ejecutar: python expresion_generadora.py

cuadrados = (n * n for n in range(1, 4))
print(next(cuadrados))
print(next(cuadrados))

# Salida esperada:
# 1
# 4
