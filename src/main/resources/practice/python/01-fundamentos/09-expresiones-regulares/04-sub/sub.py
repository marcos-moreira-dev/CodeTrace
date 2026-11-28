# sub sustituye todas las coincidencias del patrón.
# Ejecutar: python sub.py

import re

texto = "pan    y   queso"
print(re.sub(r"\s+", " ", texto))

# Salida esperada:
# pan y queso
