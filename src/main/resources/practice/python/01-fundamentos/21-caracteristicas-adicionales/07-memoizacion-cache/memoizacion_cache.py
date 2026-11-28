# cache conserva resultados por argumentos y evita recalcular subproblemas repetidos.
# Ejecutar: python memoizacion_cache.py

from functools import cache

@cache
def caminos(n):
    if n <= 1:
        return 1
    return caminos(n - 1) + caminos(n - 2)

print(caminos(6))
print(caminos(10))

# Salida esperada:
# 13
# 89
