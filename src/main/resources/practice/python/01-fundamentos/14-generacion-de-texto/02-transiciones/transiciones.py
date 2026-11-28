# Una tabla de transiciones asocia cada palabra con posibles continuaciones.
# Ejecutar: python transiciones.py

transiciones = {"el": ["gato"], "gato": ["duerme"]}
palabra = "el"
frase = [palabra]
while palabra in transiciones:
    palabra = transiciones[palabra][0]
    frase.append(palabra)
print(" ".join(frase))

# Salida esperada:
# el gato duerme
