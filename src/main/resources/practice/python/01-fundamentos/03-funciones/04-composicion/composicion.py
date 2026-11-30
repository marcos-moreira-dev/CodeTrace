# Una función puede llamar a otra para reutilizar una operación.
# Ejecutar: python composicion.py

def separador():
    print("-----")

def etiqueta():
    separador()
    print("Frutas")
    separador()

etiqueta()

# Salida esperada:
# -----
# Frutas
# -----
