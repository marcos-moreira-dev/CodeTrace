# El MCD no cambia al sustituir el par por el divisor y el residuo.
# Ejecutar: python mcd_recursivo.py

def mcd(a, b):
    if b == 0:
        return a
    return mcd(b, a % b)

print(mcd(84, 30))
print(mcd(16, 25))

# Salida esperada:
# 6
# 1
