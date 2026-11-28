# Una función externa puede leer atributos de dos
# objetos sin modificar su estado.
# Ejecutar: python duracion_entre_objetos.py

class Medicion:
    pass

def segundos(medicion):
    return medicion.minutos * 60 + medicion.segundos

def diferencia(primera, segunda):
    return segundos(segunda) - segundos(primera)

inicio = Medicion()
inicio.minutos = 2
inicio.segundos = 45
fin = Medicion()
fin.minutos = 4
fin.segundos = 10
print(diferencia(inicio, fin))

# Salida esperada:
# 85
