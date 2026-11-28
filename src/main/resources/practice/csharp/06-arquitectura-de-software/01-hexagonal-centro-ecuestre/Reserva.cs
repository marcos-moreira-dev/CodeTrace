// El dominio no conoce la persistencia.

public record Reserva(string Caballo, int Turno) {
    public bool Valida => !string.IsNullOrWhiteSpace(Caballo) && Turno > 0;
}
