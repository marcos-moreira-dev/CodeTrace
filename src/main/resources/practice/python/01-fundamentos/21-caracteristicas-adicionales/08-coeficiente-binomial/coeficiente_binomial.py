# La identidad de Pascal reduce el problema a dos coeficientes menores; cache reutiliza resultados.
# Ejecutar: python coeficiente_binomial.py

from functools import cache

@cache
def elegir(n, k):
    if k < 0 or k > n:
        return 0
    if k == 0 or k == n:
        return 1
    return elegir(n - 1, k - 1) + elegir(n - 1, k)

print(elegir(8, 2))
print(elegir(6, 3))

# Salida esperada:
# 28
# 20
