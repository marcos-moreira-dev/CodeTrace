# Un decorador recibe una función y devuelve otra que amplía su comportamiento.
# Ejecutar: python decorador_basico.py

def anunciar(funcion):
    def envoltura():
        print("Inicio")
        funcion()
    return envoltura

@anunciar
def saludar():
    print("Hola")

saludar()

# Salida esperada:
# Inicio
# Hola
