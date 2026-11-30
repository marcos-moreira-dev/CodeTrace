# join une cadenas producidas por una expresión generadora sin crear una lista explícita.
# Ejecutar: python join_generador.py

cantidades = [7, 12, 4]
texto = ", ".join(str(n) for n in cantidades)
print(texto)

# Salida esperada:
# 7, 12, 4
