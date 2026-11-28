# Cada rama puede devolver un valor distinto; return finaliza la llamada.
# Ejecutar: python retorno_condicional.py

def signo(n):
    if n < 0:
        return -1
    if n > 0:
        return 1
    return 0

print(signo(-8), signo(0), signo(3))

# Salida esperada:
# -1 0 1
