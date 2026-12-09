# Simulador integrador — C++20

## Preparación

Consulta DOMINIO.md. Copia el árbol completo y conserva las rutas de los #include. Todos los tipos de la unidad comparten namespace cs. Hay un único main.cpp, diecisiete pares .hpp/.cpp y ningún proyecto ejecutable por subcarpeta.

## Bottom-up

1. `command/Comandos.hpp` — Marcador, Comando y SumarCt
2. `command/Comandos.cpp` — Definir incremento y deshacer sobre el marcador original.
3. `infraestructura/Modelo.hpp` — Jugador, Rehen, Partida y sus invariantes
4. `infraestructura/Modelo.cpp` — Definir compra, reinicio, cambio de objetivo y registro.
5. `adapter/Ping.hpp` — TelemetriaLegada y AdaptadorPing
6. `adapter/Ping.cpp` — Convertir microsegundos a milisegundos.
7. `builder/Sala.hpp` — Sala y Configurador
8. `builder/Sala.cpp` — Completar configuración y validación.
9. `chain-of-responsibility/Cadena.hpp` — Aviso y Manejador
10. `chain-of-responsibility/Cadena.cpp` — Enlazar responsables con propiedad exclusiva y clasificar avisos.
11. `composite/Recursos.hpp` — Recurso, ArchivoMapa y CarpetaMapa
12. `composite/Recursos.cpp` — Contar hojas y transferir propiedad de hijos.
13. `factory-method/Exportadores.hpp` — Exportador como std::function y creadores
14. `factory-method/Exportadores.cpp` — Completar publicar y crear funciones de formato.
15. `observer/MarcadorObservable.hpp` — Contrato de suscripción con std::function
16. `observer/MarcadorObservable.cpp` — Registrar y notificar callbacks síncronos.
17. `strategy/Economia.hpp` — Economia y políticas eco/equipo
18. `strategy/Economia.cpp` — Cambiar y ejecutar la función descriptiva.
19. `infraestructura/Vista.hpp` — VistaConsola dependiente del modelo
20. `infraestructura/Vista.cpp` — Presentar fichas y puntuación.
21. `infraestructura/Controlador.hpp` — ControladorPartida con referencia a VistaConsola
22. `infraestructura/Controlador.cpp` — Coordinar modelo, patrones y tres rondas.
23. `facade/Fachada.hpp` — FachadaCounterStrike
24. `facade/Fachada.cpp` — Crear vista y controlador locales y devolver Partida por valor.
25. `abstract-factory/FamiliasHud.hpp` — Declarar familia de etiquetas de tema y demo.
26. `abstract-factory/FamiliasHud.cpp` — Implementar el comportamiento y la demo.
27. `decorator/Avisos.hpp` — Declarar composición de funciones que añade prefijos y demo.
28. `decorator/Avisos.cpp` — Implementar el comportamiento y la demo.
29. `factory/Chat.hpp` — Declarar fábrica simple de mensajes y demo.
30. `factory/Chat.cpp` — Implementar el comportamiento y la demo.
31. `strategy-puntuacion/Reglas.hpp` — Declarar políticas de puntuación ficticia y demo.
32. `strategy-puntuacion/Reglas.cpp` — Implementar el comportamiento y la demo.
33. `template-method/Reportes.hpp` — Declarar algoritmo de reporte con pasos virtuales y demo.
34. `template-method/Reportes.cpp` — Implementar el comportamiento y la demo.
35. `main.cpp` — Definir entrada única, fachada y selector de trece demostraciones.

## Top-down

1. `main.cpp` — Bosquejar punto de entrada y selector.
2. `facade/Fachada.hpp` — Declarar jugar_partida y su resultado.
3. `infraestructura/Controlador.hpp` — Bosquejar simular y dependencia de la vista.
4. `infraestructura/Vista.hpp` — Definir operaciones de presentación.
5. `infraestructura/Modelo.hpp` — Identificar entidades y reglas.
6. `command/Comandos.hpp` — Resolver el tipo Marcador que necesita Partida.
7. `adapter/Ping.hpp` — TelemetriaLegada y AdaptadorPing
8. `builder/Sala.hpp` — Sala y Configurador
9. `chain-of-responsibility/Cadena.hpp` — Aviso y Manejador
10. `composite/Recursos.hpp` — Recurso, ArchivoMapa y CarpetaMapa
11. `factory-method/Exportadores.hpp` — Exportador como std::function y creadores
12. `observer/MarcadorObservable.hpp` — Contrato de suscripción con std::function
13. `strategy/Economia.hpp` — Economia y políticas eco/equipo
14. `abstract-factory/FamiliasHud.hpp` — Familia de etiquetas de tema
15. `decorator/Avisos.hpp` — Composición de funciones que añade prefijos
16. `factory/Chat.hpp` — Fábrica simple de mensajes
17. `strategy-puntuacion/Reglas.hpp` — Políticas de puntuación ficticia
18. `template-method/Reportes.hpp` — Algoritmo de reporte con pasos virtuales
19. `command/Comandos.cpp` — Definir incremento y deshacer sobre el marcador original.
20. `infraestructura/Modelo.cpp` — Definir compra, reinicio, cambio de objetivo y registro.
21. `adapter/Ping.cpp` — Convertir microsegundos a milisegundos.
22. `builder/Sala.cpp` — Completar configuración y validación.
23. `chain-of-responsibility/Cadena.cpp` — Enlazar responsables con propiedad exclusiva y clasificar avisos.
24. `composite/Recursos.cpp` — Contar hojas y transferir propiedad de hijos.
25. `factory-method/Exportadores.cpp` — Completar publicar y crear funciones de formato.
26. `observer/MarcadorObservable.cpp` — Registrar y notificar callbacks síncronos.
27. `strategy/Economia.cpp` — Cambiar y ejecutar la función descriptiva.
28. `infraestructura/Vista.cpp` — Presentar fichas y puntuación.
29. `infraestructura/Controlador.cpp` — Coordinar modelo, patrones y tres rondas.
30. `facade/Fachada.cpp` — Crear vista y controlador locales y devolver Partida por valor.
31. `abstract-factory/FamiliasHud.cpp` — Completar la demostración.
32. `decorator/Avisos.cpp` — Completar la demostración.
33. `factory/Chat.cpp` — Completar la demostración.
34. `strategy-puntuacion/Reglas.cpp` — Completar la demostración.
35. `template-method/Reportes.cpp` — Completar la demostración.
36. `main.cpp` — Completar includes, selector y comprobar el enlace.

Los primeros encabezados bosquejados pueden incluir otros aún no escritos. El orden de construcción no exige que cada archivo compile antes de completar sus colaboradores. No se compilan los encabezados como ejecutables.

## Demos adicionales

| Módulo (par .hpp/.cpp) | Concepto | Argumento |
|---|---|---|
| abstract-factory/FamiliasHud | Familia de etiquetas de tema | abstract-factory |
| decorator/Avisos | Composición de funciones que añade prefijos | decorator |
| factory/Chat | Fábrica simple de mensajes | factory |
| strategy-puntuacion/Reglas | Políticas de puntuación ficticia | strategy-puntuacion |
| template-method/Reportes | Algoritmo de reporte con pasos virtuales | template-method |

Estos cinco módulos no son colaboradores directos de simular(). Los ocho patrones de la partida también tienen demostraciones. El selector referencia estáticamente las trece funciones; por ello todas las unidades .cpp son necesarias para enlazar el main original.

## Híbrido

1. Reconstruir Marcador y SumarCt; probarlos con un cliente temporal.
2. Completar modelo, configuración y vista; verificar el reinicio de ronda y el saldo.
3. Incorporar los otros patrones utilizados por el controlador.
4. Componer fachada, cinco demos adicionales y selector; verificar la sesión completa.

## Compilación y comprobación

En una copia de la raíz, con g++ 13+ y C++20 (Linux/WSL):

```sh
g++ -std=c++20 -Wall -Wextra -Werror \
  main.cpp \
  command/Comandos.cpp \
  infraestructura/Modelo.cpp \
  adapter/Ping.cpp \
  builder/Sala.cpp \
  chain-of-responsibility/Cadena.cpp \
  composite/Recursos.cpp \
  factory-method/Exportadores.cpp \
  observer/MarcadorObservable.cpp \
  strategy/Economia.cpp \
  infraestructura/Vista.cpp \
  infraestructura/Controlador.cpp \
  facade/Fachada.cpp \
  abstract-factory/FamiliasHud.cpp \
  decorator/Avisos.cpp \
  factory/Chat.cpp \
  strategy-puntuacion/Reglas.cpp \
  template-method/Reportes.cpp -o ejemplo
./ejemplo
./ejemplo adapter
```

Cada .cpp aparece una sola vez. En Windows con MinGW compatible, utiliza el mismo listado en una línea de PowerShell, salida ejemplo.exe y ejecución .\ejemplo.exe. No mezcles otros proyectos ni repitas main.cpp mediante un comodín adicional.

Resultado de partida: CT 2 — T 1, Resultado: Gana CT, Créditos Astra: 1550 y Reporte: CT=2. Adapter imprime Ping: 42 ms. Un argumento no reconocido produce código de salida 1.

## Arquitectura

![Dependencias entre módulos](arquitectura.svg)

Las flechas continuas representan dependencias de inclusión entre archivos (agrupados por módulo). No indican el orden de compilación o de ejecución. Las dependencias de bibliotecas estándar y las inclusiones de un .cpp hacia su propio .hpp se omiten.
