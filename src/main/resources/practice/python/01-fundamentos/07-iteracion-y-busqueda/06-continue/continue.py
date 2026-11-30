# continue omite el resto de la iteración actual.
# Ejecutar: python continue.py

for n in range(1, 6):
    if n == 3:
        continue
    print(n)

# Salida esperada:
# 1
# 2
# 4
# 5
