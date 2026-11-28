# Comparar una representación numérica de los atributos
# permite decidir el orden entre dos objetos.
# Ejecutar: python comparar_objetos.py

class Marca:
    pass

def posterior(a, b):
    return a.hora * 60 + a.minuto > b.hora * 60 + b.minuto

primera = Marca()
primera.hora = 8
primera.minuto = 50
segunda = Marca()
segunda.hora = 9
segunda.minuto = 5
print(posterior(segunda, primera))

# Salida esperada:
# True
