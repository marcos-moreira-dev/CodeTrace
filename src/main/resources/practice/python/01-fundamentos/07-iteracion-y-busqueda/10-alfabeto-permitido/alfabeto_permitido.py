# La validación falla si algún carácter está fuera del alfabeto permitido.
# Ejecutar: python alfabeto_permitido.py

def valido(codigo, alfabeto):
    for simbolo in codigo:
        if simbolo not in alfabeto:
            return False
    return True

print(valido("ABBA", "AB"))
print(valido("ABC", "AB"))

# Salida esperada:
# True
# False
