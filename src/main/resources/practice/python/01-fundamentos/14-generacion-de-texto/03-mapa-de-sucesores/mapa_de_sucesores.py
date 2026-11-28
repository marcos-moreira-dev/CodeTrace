# Un par de palabras sirve de clave para almacenar
# todos los sucesores observados.
# Ejecutar: python mapa_de_sucesores.py

palabras = "la casa es roja la casa es grande".split()
sucesores = {}
for i in range(len(palabras) - 2):
    clave = tuple(palabras[i:i + 2])
    sucesores.setdefault(clave, []).append(palabras[i + 2])
print(sucesores[("casa", "es")])

# Salida esperada:
# ['roja', 'grande']
