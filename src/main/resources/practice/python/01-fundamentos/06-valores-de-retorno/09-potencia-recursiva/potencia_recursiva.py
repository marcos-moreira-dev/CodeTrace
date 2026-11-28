# Una potencia positiva se reduce dividiendo por la base hasta llegar a uno.
# Ejecutar: python potencia_recursiva.py

def potencia_de(n, base):
    if n == 1:
        return True
    if n < 1 or base < 2 or n % base != 0:
        return False
    return potencia_de(n // base, base)

print(potencia_de(125, 5))
print(potencia_de(45, 5))
print(potencia_de(1, 5))

# Salida esperada:
# True
# False
# True
