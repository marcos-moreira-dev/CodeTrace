# range(n) produce los enteros desde 0 hasta n - 1; el bucle repite el cuerpo.
# Ejecutar: python repeticion.py

def repetir(mensaje, veces):
    for i in range(veces):
        print(mensaje)

repetir("Listo", 3)

# Salida esperada:
# Listo
# Listo
# Listo
