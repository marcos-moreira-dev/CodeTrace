# Una función interna conserva acceso a las variables del ámbito que la creó.
# Ejecutar: python closure.py

def multiplicador(factor):
    def multiplicar(n):
        return n * factor
    return multiplicar

triple = multiplicador(3)
print(triple(5))

# Salida esperada:
# 15
