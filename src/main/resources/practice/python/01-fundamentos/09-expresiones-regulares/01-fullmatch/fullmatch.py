# fullmatch exige que el patrón coincida con toda la cadena.
# Ejecutar: python fullmatch.py

import re

print(re.fullmatch(r"[0-9]{4}", "2026") is not None)
print(re.fullmatch(r"[0-9]{4}", "A123") is not None)

# Salida esperada:
# True
# False
