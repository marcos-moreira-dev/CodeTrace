# Asignar una lista comparte el objeto; copy crea una copia superficial.
# Ejecutar: python referencias_y_copia.py

original = [1, 2]
alias = original
copia = original.copy()
alias.append(3)
print(original)
print(copia)

# Salida esperada:
# [1, 2, 3]
# [1, 2]
