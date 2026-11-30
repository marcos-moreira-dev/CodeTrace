# Un parámetro permite reutilizar la misma operación con distintos valores.
# Ejecutar: python generalizacion.py

def linea(simbolo, cantidad):
    print(simbolo * cantidad)

linea("*", 4)
linea("=", 6)

# Salida esperada:
# ****
# ======
