# and no evalúa el segundo operando cuando el primero es falso.
# Ejecutar: python cortocircuito.py

divisor = 0
if divisor != 0 and 12 / divisor > 2:
    print("Válido")
else:
    print("No válido")

# Salida esperada:
# No válido
