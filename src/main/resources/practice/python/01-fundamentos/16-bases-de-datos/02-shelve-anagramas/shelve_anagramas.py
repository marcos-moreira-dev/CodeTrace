# shelve guarda objetos por clave de texto; una lista
# modificada debe reasignarse para persistir el cambio.
# Ejecutar: python shelve_anagramas.py

import shelve

base = shelve.open("palabras", flag="n")
for palabra in ["roma", "mora", "luna"]:
    clave = "".join(sorted(palabra))
    grupo = base.get(clave, [])
    grupo.append(palabra)
    base[clave] = grupo
base.close()
base = shelve.open("palabras", flag="r")
print(base["amor"])
base.close()

# Salida esperada:
# ['roma', 'mora']
