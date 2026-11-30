# Para comprobar requisitos se recorre el conjunto requerido, no la palabra.
# Ejecutar: python caracteres_obligatorios.py

def contiene_requisitos(texto, requisitos):
    for letra in requisitos:
        if letra not in texto:
            return False
    return True

print(contiene_requisitos("motor", "tom"))
print(contiene_requisitos("motor", "xyz"))

# Salida esperada:
# True
# False
