// El puerto representa las operaciones requeridas por la aplicación.

public interface IReservas {
    bool Existe(Reserva reserva);
    void Guardar(Reserva reserva);
}
