# Ordenar pares por su segundo elemento permite clasificar frecuencias de mayor
# a menor.
# Ejecutar: python frecuencias_ordenadas.py

def cantidad(par):
    return par[1]

frecuencias = {"a": 2, "e": 5, "i": 1}
for letra, veces in sorted(frecuencias.items(), key=cantidad, reverse=True):
    print(letra, veces)

# Salida esperada:
# e 5
# a 2
# i 1
