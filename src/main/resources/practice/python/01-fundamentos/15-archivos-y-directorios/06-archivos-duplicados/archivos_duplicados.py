# Dos archivos con el mismo resumen son candidatos
# a duplicados; comparar los bytes confirma la igualdad.
# Ejecutar: python archivos_duplicados.py

from pathlib import Path
from hashlib import sha256

Path("a.txt").write_bytes(b"cafe")
Path("b.txt").write_bytes(b"cafe")
Path("c.txt").write_bytes(b"te")
grupo = {}
for nombre in ["a.txt", "b.txt", "c.txt"]:
    datos = Path(nombre).read_bytes()
    clave = sha256(datos).hexdigest()
    if clave in grupo:
        anterior = grupo[clave]
        if Path(anterior).read_bytes() == datos:
            print(anterior, nombre)
    else:
        grupo[clave] = nombre

# Salida esperada:
# a.txt b.txt
