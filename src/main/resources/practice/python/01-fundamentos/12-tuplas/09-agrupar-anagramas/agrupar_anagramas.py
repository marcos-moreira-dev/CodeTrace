# Una tupla de letras ordenadas sirve como clave común para las palabras que son
# anagramas.
# Ejecutar: python agrupar_anagramas.py

grupos = {}
for palabra in ["ramo", "amor", "mora", "luz"]:
    clave = tuple(sorted(palabra))
    if clave not in grupos:
        grupos[clave] = []
    grupos[clave].append(palabra)

for grupo in grupos.values():
    if len(grupo) > 1:
        print(grupo)

# Salida esperada:
# ['ramo', 'amor', 'mora']
