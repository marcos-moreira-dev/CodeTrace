// El caso de uso depende de la interfaz y aplica la regla de duplicados.

public class Reservar(IReservas repo) {
    public bool Ejecutar(Reserva reserva) {
        if (!reserva.Valida || repo.Existe(reserva)) return false;
        repo.Guardar(reserva);
        return true;
    }
}
