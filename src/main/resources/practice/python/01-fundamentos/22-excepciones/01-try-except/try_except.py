# except captura una excepción del tipo indicado y permite continuar.
# Ejecutar: python try_except.py

try:
    numero = int("abc")
except ValueError:
    print("Número inválido")

# Salida esperada:
# Número inválido
