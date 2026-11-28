# Un condicional interno solo se evalúa si se entra en el bloque exterior.
# Ejecutar: python condicional_anidado.py

saldo = 20
precio = 12
stock = 0
if saldo >= precio:
    if stock > 0:
        print("Comprar")
    else:
        print("Agotado")

# Salida esperada:
# Agotado
