// CodeTrace | Referencia: Java 21 LTS / JDK 21
// Dominio: Arena Táctica; reportes de una ronda ficticia por equipos.
// Glosario: rehén = personaje virtual a rescatar; MP9 = subfusil del juego.
// Minimapa: pequeña vista del mapa; no se enseña uso real de armas.
// Compilar: javac --release 21 -encoding UTF-8 -d . EventoPartida.java MainCadenaResponsabilidad.java ManejadorEquipamiento.java ManejadorEvento.java ManejadorObjetivo.java ManejadorReconocimiento.java TipoEvento.java
// Ejecutar: java -cp . codetrace.practica.patrones.cadena.MainCadenaResponsabilidad
package codetrace.practica.patrones.cadena;

/** Segundo eslabón: recibe reportes sobre posición enemiga. */
public final class ManejadorReconocimiento extends ManejadorEvento {
    // Selecciona su categoría y delega cualquier evento ajeno a su responsabilidad.
    @Override
    public String atender(EventoPartida evento) {
        if (evento.tipo() == TipoEvento.ENEMIGO) {
            return "Reconocimiento: " + evento.detalle();
        }
        return delegar(evento);
    }
}

// Salida esperada:
//   Objetivo: rehén virtual rescatado
//   Reconocimiento: rival visto en el minimapa
//   Equipamiento: MP9 registrado en inventario virtual
//   Sin responsable: señal desconocida
