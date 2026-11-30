# El punto de composición conecta el caso de uso con infraestructura.
# python main.py

from caso import Registrar
from memoria import Memoria

repo = Memoria()
print(Registrar(repo).ejecutar(4))
print(len(repo.ordenes))

# Salida esperada:
# 12
# 1
