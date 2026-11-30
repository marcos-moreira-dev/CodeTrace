// CodeTrace | Referencia: C++20 / g++ 13+
// Compilar: g++ -std=c++20 -Wall -Wextra main.cpp Comandos.cpp -o main.exe
// Ejecutar: main.exe
// Desde la carpeta del ejercicio, en una copia.

#include "Comandos.hpp"
#include <stdexcept>
#include <utility>

// Aplica al receptor el cambio solicitado por el comando.
void Editor::agregar(const std::string& parte){texto_+=parte;}
// Reemplaza el estado del receptor por una versión anterior.
void Editor::restaurar(std::string anterior){texto_=std::move(anterior);}
// Expone el estado actual sin transferir propiedad.
const std::string& Editor::texto()const{return texto_;}
// Vincula la petición con el receptor y conserva el texto que añadirá.
AgregarTexto::AgregarTexto(Editor& e,std::string parte)
    :receptor(e),parte(std::move(parte)){}
// Captura el estado anterior antes de modificarlo y evita ejecutar dos veces el mismo comando.
void AgregarTexto::ejecutar(){
    if(anterior)throw std::logic_error("Ya ejecutado");
    anterior=receptor.texto();
    receptor.agregar(parte);
}
// Restaura la captura y vuelve a habilitar la ejecución del comando.
void AgregarTexto::deshacer(){
    if(!anterior)throw std::logic_error("No ejecutado");
    receptor.restaurar(*anterior);
    anterior.reset();
}

// Salida esperada:
//   Hola
