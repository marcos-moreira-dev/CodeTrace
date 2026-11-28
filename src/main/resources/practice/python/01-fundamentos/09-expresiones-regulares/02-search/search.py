# search encuentra la primera coincidencia en cualquier posición.
# Ejecutar: python search.py

import re

resultado = re.search(r"[0-9]+", "Pedido 48 listo")
print(resultado.group())

# Salida esperada:
# 48
