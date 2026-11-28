# raise permite señalar explícitamente una condición inválida.
# Ejecutar: python raise.py

def retirar(cantidad):
    if cantidad < 0:
        raise ValueError("Cantidad negativa")

try:
    retirar(-2)
except ValueError as error:
    print(error)

# Salida esperada:
# Cantidad negativa
