# Un gestor de contexto ejecuta __enter__ al entrar y __exit__ al abandonar el bloque.
# Ejecutar: python protocolo.py

class Recurso:
    def __enter__(self):
        print("Abrir")
        return self

    def __exit__(self, tipo, valor, traza):
        print("Cerrar")

with Recurso():
    print("Usar")

# Salida esperada:
# Abrir
# Usar
# Cerrar
