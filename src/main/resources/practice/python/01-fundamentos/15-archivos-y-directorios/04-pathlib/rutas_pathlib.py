# Path representa una ruta y ofrece operaciones sobre archivos.
# Ejecutar: python rutas_pathlib.py

from pathlib import Path

ruta = Path("datos") / "ventas.txt"
print(ruta.name)
print(ruta.suffix)

# Salida esperada:
# ventas.txt
# .txt
