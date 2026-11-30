// CodeTrace | Referencia: Java 21 LTS / JDK 21
// Dominio: Arena Táctica; reportes de una ronda ficticia por equipos.
// Glosario: rehén = personaje virtual a rescatar; MP9 = subfusil del juego.
// Minimapa: pequeña vista del mapa; no se enseña uso real de armas.
// Compilar: javac --release 21 -encoding UTF-8 -d . EventoPartida.java MainCadenaResponsabilidad.java ManejadorEquipamiento.java ManejadorEvento.java ManejadorObjetivo.java ManejadorReconocimiento.java TipoEvento.java
// Ejecutar: java -cp . codetrace.practica.patrones.cadena.MainCadenaResponsabilidad
package codetrace.practica.patrones.cadena;

import java.util.List;

/**
 * Demostración de Chain of Responsibility con reportes de una partida táctica.
 *
 * <p>El cliente conoce el primer eslabón; no necesita preguntar qué clase
 * concreta puede atender cada evento. Cada handler conserva una única
 * responsabilidad y delega las solicitudes que no reconoce.</p>
 *
 * <p>Prueba los tres responsables y la ausencia de uno compatible.</p>
 */
public final class MainCadenaResponsabilidad {
    // Ensamble del cliente: configura el orden de responsables y envía todos los eventos al primer eslabón.
    public static void main(String[] args) {
        ManejadorEvento primero = new ManejadorObjetivo();
        primero.enlazar(new ManejadorReconocimiento())
               .enlazar(new ManejadorEquipamiento());

        List<EventoPartida> eventos = List.of(
                new EventoPartida(TipoEvento.OBJETIVO, "rehén virtual rescatado"),
                new EventoPartida(TipoEvento.ENEMIGO, "rival visto en el minimapa"),
                new EventoPartida(TipoEvento.EQUIPAMIENTO, "MP9 registrado en inventario virtual"),
                new EventoPartida(TipoEvento.OTRO, "señal desconocida")
        );
        List<String> esperado = List.of(
                "Objetivo: rehén virtual rescatado",
                "Reconocimiento: rival visto en el minimapa",
                "Equipamiento: MP9 registrado en inventario virtual",
                "Sin responsable: señal desconocida"
        );
        // Comprueba que cada solicitud llega al primer responsable compatible o produce la respuesta de ausencia.
        for (int i = 0; i < eventos.size(); i++) {
            String respuesta = primero.atender(eventos.get(i));
            if (!respuesta.equals(esperado.get(i))) {
                throw new AssertionError("Respuesta inesperada: " + respuesta);
            }
            System.out.println(respuesta);
        }
    }
}

// Salida esperada:
//   Objetivo: rehén virtual rescatado
//   Reconocimiento: rival visto en el minimapa
//   Equipamiento: MP9 registrado en inventario virtual
//   Sin responsable: señal desconocida
