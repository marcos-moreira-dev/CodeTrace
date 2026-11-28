# Una secuencia es palíndroma si coincide con su versión invertida.
# Ejecutar: python palindromo.py

def es_palindromo(palabra):
    return list(palabra) == list(reversed(palabra))

print(es_palindromo("radar"))
print(es_palindromo("reloj"))

# Salida esperada:
# True
# False
