# Una función especializada reutiliza una operación más general.
# Ejecutar: python generalizar_marco.py

def bloque(ancho, alto, simbolo):
    for fila in range(alto):
        print(simbolo * ancho)

def cuadrado(lado, simbolo):
    bloque(lado, lado, simbolo)

cuadrado(2, "*")
bloque(4, 2, "-")

# Salida esperada:
# **
# **
# ----
# ----
