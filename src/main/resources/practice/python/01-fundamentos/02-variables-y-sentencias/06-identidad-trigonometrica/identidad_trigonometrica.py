# La aritmética de coma flotante aproxima las identidades matemáticas.
# Ejecutar: python identidad_trigonometrica.py

import math

angulo = 0.7
resultado = math.sin(angulo)**2 + math.cos(angulo)**2
print(round(resultado, 12))

# Salida esperada:
# 1.0
