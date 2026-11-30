# Cada llamada reduce el problema y transporta un resultado parcial.
# Ejecutar: python recursion_acumulador.py

def sumar_pares(n, total):
    if n == 0:
        print(total)
    else:
        sumar_pares(n - 1, total + 2 * n)

sumar_pares(4, 0)

# Salida esperada:
# 20
