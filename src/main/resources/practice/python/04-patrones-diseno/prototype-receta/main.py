# python main.py

from receta import Receta
base = Receta("Ensalada", ["Tomate"])
copia = base.clonar()
copia.ingredientes.append("Lechuga")
print(", ".join(base.ingredientes))
print(", ".join(copia.ingredientes))

# Salida esperada:
# Tomate
# Tomate, Lechuga
