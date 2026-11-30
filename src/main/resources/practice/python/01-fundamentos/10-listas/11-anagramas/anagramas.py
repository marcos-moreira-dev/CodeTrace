# Ordenar las letras conserva sus multiplicidades; dos palabras son anagramas si
# los resultados coinciden.
# Ejecutar: python anagramas.py

def son_anagramas(a, b):
    return sorted(a) == sorted(b)

print(son_anagramas("ramo", "amor"))
print(son_anagramas("casa", "saco"))

# Salida esperada:
# True
# False
