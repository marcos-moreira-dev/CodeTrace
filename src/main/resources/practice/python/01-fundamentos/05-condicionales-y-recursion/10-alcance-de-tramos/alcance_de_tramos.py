# Un condicional compara cada tramo con la suma de los otros dos.
# Ejecutar: python alcance_de_tramos.py

def cerrar_circuito(a, b, c):
    if a > b + c or b > a + c or c > a + b:
        print("No alcanza")
    else:
        print("Alcanza")

cerrar_circuito(5, 7, 8)
cerrar_circuito(9, 2, 4)
cerrar_circuito(2, 3, 5)

# Salida esperada:
# Alcanza
# No alcanza
# Alcanza
