# doctest ejecuta ejemplos escritos en una docstring y compara sus resultados.
# Ejecutar: python prueba_docstring.py

import doctest

def doble(n):
    """
    >>> doble(3)
    6
    >>> doble(-2)
    -4
    """
    return n * 2

resultado = doctest.testmod()
print(resultado.attempted, resultado.failed)

# Salida esperada:
# 2 0
