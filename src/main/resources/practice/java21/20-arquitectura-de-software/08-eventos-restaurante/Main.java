// Tema:
// Arquitectura orientada a eventos. Cocina cambia el estado de un pedido y publica PedidoListo; el mostrador se suscribe sin que Cocina lo conozca. Bus síncrono local, sin persistencia, broker ni garantías de entrega distribuida.
// Rol: Suscripción y cableado; la segunda orden no produce otro evento.
// Modalidad: aplicación real de consola, datos ficticios en memoria.
// Compilar: javac --release 21 -encoding UTF-8 -d build dominio/Pedido.java eventos/PedidoListo.java eventos/BusEventos.java cocina/Cocina.java mostrador/AvisadorPedidos.java Main.java
// Ejecutar: java -cp build Main (desde la raíz del microproyecto).

import cocina.Cocina;
import dominio.Pedido;
import eventos.BusEventos;
import mostrador.AvisadorPedidos;

public class Main {
    // Conecta publicador y suscriptor mediante el bus y verifica que un pedido solo pueda completarse una vez.
    public static void main(String[] args) {
        BusEventos bus = new BusEventos();
        bus.suscribir(new AvisadorPedidos()::recibir);
        Cocina cocina = new Cocina(bus);
        Pedido pedido = new Pedido(7);
        cocina.terminar(pedido);
        try { cocina.terminar(pedido); }
        catch (IllegalStateException e) { System.out.println("Pedido ya terminado"); }
    }
}

// Salida esperada:
// Mostrador: pedido 7 listo
// Pedido ya terminado
