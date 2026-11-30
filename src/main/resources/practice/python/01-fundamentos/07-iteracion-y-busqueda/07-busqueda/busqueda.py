# Una búsqueda lineal examina candidatos hasta hallar una coincidencia.
# Ejecutar: python busqueda.py

def buscar_multiplo():
    for n in range(11, 30):
        if n % 7 == 0:
            return n

print(buscar_multiplo())

# Salida esperada:
# 14
