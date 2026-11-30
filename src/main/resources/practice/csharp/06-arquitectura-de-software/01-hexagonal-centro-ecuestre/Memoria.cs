// La infraestructura implementa el puerto mediante un conjunto.

public class Memoria : IReservas {
    private readonly HashSet<Reserva> datos = [];
    public bool Existe(Reserva reserva) => datos.Contains(reserva);
    public void Guardar(Reserva reserva) => datos.Add(reserva);
}
