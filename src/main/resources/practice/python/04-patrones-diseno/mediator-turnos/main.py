# python main.py

from central import Central
from puesto import Puesto
central = Central()
caja = Puesto("Caja", central)
Puesto("Ventanilla", central)
caja.llamar("Ventanilla", 5)
print(caja.llamar("Ausente", 6))

# Salida esperada:
# Ventanilla: Turno 5
# False
