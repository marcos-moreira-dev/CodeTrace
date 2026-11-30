// CodeTrace | Referencia: C++20
// Compilar: g++ -std=c++20 -Wall -Wextra abstract-factory/FamiliasHud.cpp adapter/Ping.cpp builder/Sala.cpp chain-of-responsibility/Cadena.cpp command/Comandos.cpp composite/Recursos.cpp decorator/Avisos.cpp facade/Fachada.cpp factory-method/Exportadores.cpp factory/Chat.cpp infraestructura/Controlador.cpp infraestructura/Modelo.cpp infraestructura/Vista.cpp main.cpp observer/MarcadorObservable.cpp strategy-puntuacion/Reglas.cpp strategy/Economia.cpp template-method/Reportes.cpp -o main.exe
// Ejecutar: main.exe composite
// Desde una copia de la raíz de 05-patrones-diseno-counter-strike.
// Dominio: Counter-Strike — árbol de mapas de Counter-Strike.
// Patrón: Composite.
// Glosario: CT/T = bandos; NPC = personaje no jugable; HUD = indicadores de pantalla.
// Implementación: enlazar este .cpp junto con main.cpp y los demás módulos.
#include "Recursos.hpp"

namespace cs {

// Transfiere al compuesto la propiedad exclusiva de un recurso válido.
void CarpetaMapa::agregar(std::unique_ptr<Recurso> hijo) { hijos_.push_back(std::move(hijo)); }

// Una hoja contribuye una unidad al recuento de mapas.
int ArchivoMapa::contar() const { return 1; }

// Recorre los hijos a través del contrato común y agrega sus contribuciones.
int CarpetaMapa::contar() const {
        int total = 0;
        // Cada recurso, hoja o carpeta, implementa la misma operación virtual.
        for (const auto& hijo : hijos_) total += hijo->contar();
        return total;
    }

// Construye una jerarquía de carpetas y hojas y consulta el total desde la raíz.
void demo_composite() {
    CarpetaMapa raiz;
    auto oficiales = std::make_unique<CarpetaMapa>();
    oficiales->agregar(std::make_unique<ArchivoMapa>("de_dust2"));
    oficiales->agregar(std::make_unique<ArchivoMapa>("de_inferno"));
    // move transfiere la propiedad de la subcarpeta al árbol.
    raiz.agregar(std::move(oficiales));
    raiz.agregar(std::make_unique<ArchivoMapa>("cs_office"));
    std::cout << "Mapas registrados: " << raiz.contar() << '\n';
}

} // namespace cs

// Salida esperada:
//   Mapas registrados: 3
