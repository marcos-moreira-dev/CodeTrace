# Una función puede recibir un objeto y consultar sus atributos.
# Ejecutar: python funcion_con_objeto.py

class Rectangulo:
    pass

def area(rectangulo):
    return rectangulo.base * rectangulo.altura

figura = Rectangulo()
figura.base = 4
figura.altura = 3
print(area(figura))

# Salida esperada:
# 12
