// CodeTrace | Referencia: C++20
// Compilar: g++ -std=c++20 -Wall -Wextra abstract-factory/FamiliasHud.cpp adapter/Ping.cpp builder/Sala.cpp chain-of-responsibility/Cadena.cpp command/Comandos.cpp composite/Recursos.cpp decorator/Avisos.cpp facade/Fachada.cpp factory-method/Exportadores.cpp factory/Chat.cpp infraestructura/Controlador.cpp infraestructura/Modelo.cpp infraestructura/Vista.cpp main.cpp observer/MarcadorObservable.cpp strategy-puntuacion/Reglas.cpp strategy/Economia.cpp template-method/Reportes.cpp -o main.exe
// Ejecutar: main.exe
// Desde una copia de la raíz de 05-patrones-diseno-counter-strike.
// Dominio: Counter-Strike — rescate de NPC y marcador de una partida virtual.
// Glosario: CT/T = bandos; MP9 = subfusil como objeto virtual; eco = ahorro.

#pragma once
#include "Vista.hpp"
namespace cs {
// Controlador MVC que coordina la sesión y utiliza una vista cuya vida útil es externa.
class ControladorPartida {
    VistaConsola& vista_;
public:
    // Recibe una vista prestada; no adquiere su propiedad.
    explicit ControladorPartida(VistaConsola& vista) : vista_(vista) {}
    // Ejecuta la demostración completa y retorna su modelo resultante.
    Partida simular();
};
}

// Salida esperada:
//   === COUNTER-STRIKE | PARTIDA DIDÁCTICA ===
//   Mapa: cs_office | Rondas: 3 | Ping: 42 ms
//   Equipos: CT (Astra, Nilo) vs T (Rook, Vega)
//   Mapas registrados: 2
//   --- RONDA 1 ---
//   Eco: guardar 1600 créditos
//   Rescate: Elena llegó a la zona de extracción
//   Rehén Elena: RESCATADO | escolta=Astra | calma=50 | integridad=92
//   Marcador: CT 1 - 0 T
//   --- RONDA 2 ---
//   Equipo: asignar 1900 créditos virtuales
//   Inventario: MP9 registrado como objeto virtual
//   Tiempo agotado sin rescate
//   Marcador: CT 1 - 1 T
//   --- RONDA 3 ---
//   Eco: guardar 1250 créditos
//   Rescate: Omar llegó a la zona de extracción
//   Rehén Omar: RESCATADO | escolta=Astra | calma=36 | integridad=86
//   Marcador: CT 2 - 1 T
//   === FIN DE LA PARTIDA ===
//   Resultado: Gana CT
//   Créditos Astra: 1550
//   Reporte: CT=2
