# CodeTrace | Referencia: Ruby 3.3
# Ejecutar: ruby main.rb
# Comandos desde la carpeta del ejercicio, en una copia.

# Linked List simple CIRCULAR: tail.next enlaza con head.
# Insertar/rotar O(1), recorrer O(n) con contador.
class ListaCircular
  Nodo = Struct.new(:valor, :siguiente)
  # El anillo vacío no tiene último nodo; la cantidad permite limitar el recorrido.
  def initialize
    @ultimo = nil
    @cantidad = 0
  end

  # Añade un último nodo en O(1) preservando el enlace circular.
  def agregar(valor)
    n = Nodo.new(valor, nil)
    if @ultimo.nil?
      n.siguiente = n
    else
      n.siguiente = @ultimo.siguiente
      @ultimo.siguiente = n
    end
    @ultimo = n
    @cantidad += 1
  end

  # Avanza el inicio lógico sin modificar los enlaces ni copiar los valores.
  def rotar
    @ultimo = @ultimo.siguiente unless @ultimo.nil?
  end

  # Recorre una sola vuelta; buscar nil no terminaría en un anillo no vacío.
  def valores
    return [] if @ultimo.nil?
    n = @ultimo.siguiente
    Array.new(@cantidad) do
      dato = n.valor
      n = n.siguiente
      dato
    end
  end
end

# Salida esperada:
#   ["Luis", "Mia", "Ana"]
