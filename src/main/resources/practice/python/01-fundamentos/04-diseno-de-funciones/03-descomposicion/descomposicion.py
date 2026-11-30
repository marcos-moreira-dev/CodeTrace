# Una función puede delegar partes de una tarea a funciones más pequeñas.
# Ejecutar: python descomposicion.py

def titulo():
    print("RECIBO")

def detalle():
    print("Pan: 2")

def recibo():
    titulo()
    detalle()

recibo()

# Salida esperada:
# RECIBO
# Pan: 2
