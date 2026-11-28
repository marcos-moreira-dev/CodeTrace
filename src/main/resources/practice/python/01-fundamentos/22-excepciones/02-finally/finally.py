# finally se ejecuta tanto si hay excepción como si no la hay.
# Ejecutar: python finally.py

try:
    print(8 // 0)
except ZeroDivisionError:
    print("División inválida")
finally:
    print("Fin")

# Salida esperada:
# División inválida
# Fin
