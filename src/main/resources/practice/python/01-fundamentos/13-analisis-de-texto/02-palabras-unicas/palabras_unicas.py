# Un conjunto elimina duplicados; sorted permite mostrar un orden estable.
# Ejecutar: python palabras_unicas.py

palabras = "sol luna sol mar".split()
print(sorted(set(palabras)))

# Salida esperada:
# ['luna', 'mar', 'sol']
