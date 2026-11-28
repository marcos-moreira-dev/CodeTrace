# Cada llamada devuelve un resultado parcial hasta llegar al caso base.
# Ejecutar: python recursion_con_retorno.py

def suma(n):
    if n == 0:
        return 0
    return n + suma(n - 1)

print(suma(5))

# Salida esperada:
# 15
