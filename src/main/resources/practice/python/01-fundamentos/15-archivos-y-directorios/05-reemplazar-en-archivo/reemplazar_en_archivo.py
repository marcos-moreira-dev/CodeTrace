# replace crea una cadena nueva; el archivo de destino
# recibe el texto modificado sin alterar el origen.
# Ejecutar: python reemplazar_en_archivo.py

def reemplazar(origen, destino, anterior, nuevo):
    archivo = open(origen, encoding="utf-8")
    texto = archivo.read()
    archivo.close()
    archivo = open(destino, "w", encoding="utf-8")
    archivo.write(texto.replace(anterior, nuevo))
    archivo.close()

archivo = open("original.txt", "w", encoding="utf-8")
archivo.write("agua y agua")
archivo.close()
reemplazar("original.txt", "copia.txt", "agua", "jugo")
archivo = open("copia.txt", encoding="utf-8")
print(archivo.read())
archivo.close()

# Salida esperada:
# jugo y jugo
