# CodeTrace | Referencia: Python 3.12
# Universo compartido: Arena Táctica, juego competitivo ficticio por equipos.
# Dominio: Editor del plan de equipo para una ronda del videojuego.
# Patrón command: Encapsular una edición y permitir deshacerla.
# Glosario: Ronda: segmento breve de la partida; deshacer: restaurar el estado anterior.
# Ejecutar: python -B main.py
# Desde la carpeta del ejercicio, en una copia.

"""Cliente Command con historial LIFO y deshacer.

La UI o cliente solamente construye y despacha Comando; Editor es
el receptor del cambio. Un comando puede guardarse en historial
para deshacerlo sin conocer los detalles internos del editor.
"""
from comandos import Editor, AgregarTexto, Comando

# Demuestra que el historial puede deshacer la última edición sin manipular el texto directamente.
def main() -> None:
    e=Editor()
    # La lista actúa como pila de comandos ya ejecutados.
    historial: list[Comando]=[]
    for texto in ("Hola"," mundo"):
        c=AgregarTexto(e,texto);c.ejecutar();historial.append(c)
    assert e.texto=="Hola mundo"
    # Aplica la operación inversa de la última acción, en orden LIFO.
    historial.pop().deshacer()
    assert e.texto=="Hola"
    print(e.texto)

if __name__ == "__main__":
    main()

# Salida esperada de consola:
#   Hola
# Deshacer el último comando recupera el estado previo del editor.
