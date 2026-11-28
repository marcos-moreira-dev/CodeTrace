# Los grupos alternativos permiten contar variantes de una palabra sin incluir
# coincidencias parciales.
# Ejecutar: python variantes_de_palabra.py

import re

lineas = ["La flor crece", "Hay flores", "Florece el jardín", "Un florero"]
patron = r"\bflor(?:es)?\b"
for linea in lineas:
    if re.search(patron, linea, re.IGNORECASE):
        print(linea)

# Salida esperada:
# La flor crece
# Hay flores
