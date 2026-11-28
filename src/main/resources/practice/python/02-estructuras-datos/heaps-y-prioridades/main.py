# CodeTrace | Referencia: Python 3.12
# Ejecutar: python -B main.py
# Desde la carpeta del ejercicio, en una copia.

"""Cliente de heap: prioridad distinta del orden FIFO.

Una cola FIFO devuelve el trabajo más antiguo; una cola de prioridad
devuelve la prioridad numérica menor. Para igual prioridad usamos un
segundo criterio de llegada; heapq solo garantiza el orden de tuplas.
Esto conecta con Dijkstra, que utiliza una cola de prioridades.
"""
from cola_prioridad import ColaPrioridad


# Demuestra que la prioridad manda y que los empates respetan el orden de llegada.
def main() -> None:
    cola = ColaPrioridad()
    cola.encolar("informe", 3)
    cola.encolar("factura", 1)
    cola.encolar("correo", 1)
    salida = [cola.extraer(), cola.extraer(), cola.extraer()]
    assert salida == ["factura", "correo", "informe"]
    print(salida)


if __name__ == "__main__":
    main()

# Salida esperada:
#   ['factura', 'correo', 'informe']
