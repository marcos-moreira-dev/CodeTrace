# defaultdict crea el valor inicial al acceder a una clave nueva.
# Ejecutar: python agrupar_defaultdict.py

from collections import defaultdict

grupos = defaultdict(list)
for categoria, objeto in [("fruta", "pera"), ("pan", "molde"), ("fruta", "uva")]:
    grupos[categoria].append(objeto)
print(grupos["fruta"])
print(grupos["pan"])

# Salida esperada:
# ['pera', 'uva']
# ['molde']
