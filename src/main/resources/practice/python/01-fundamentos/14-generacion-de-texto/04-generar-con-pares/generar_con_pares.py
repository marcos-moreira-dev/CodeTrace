# Cada palabra generada desplaza la ventana: el segundo
# componente del par pasa a ser el primero.
# Ejecutar: python generar_con_pares.py

from random import Random

azar = Random(8)
sucesores = {("sol", "y"): ["mar"],
             ("y", "mar"): ["azul"],
             ("mar", "azul"): ["sol"],
             ("azul", "sol"): ["y"]}
par = ("sol", "y")
resultado = list(par)
for _ in range(4):
    siguiente = azar.choice(sucesores[par])
    resultado.append(siguiente)
    par = (par[1], siguiente)
print(" ".join(resultado))

# Salida esperada:
# sol y mar azul sol y
