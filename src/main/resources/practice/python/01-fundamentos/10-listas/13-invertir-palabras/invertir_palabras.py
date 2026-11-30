# split separa palabras, reverse invierte la lista y join reconstruye la frase.
# Ejecutar: python invertir_palabras.py

def invertir_frase(frase):
    palabras = frase.lower().split()
    palabras.reverse()
    return " ".join(palabras).capitalize()

print(invertir_frase("Hoy llueve mucho"))

# Salida esperada:
# Mucho llueve hoy
