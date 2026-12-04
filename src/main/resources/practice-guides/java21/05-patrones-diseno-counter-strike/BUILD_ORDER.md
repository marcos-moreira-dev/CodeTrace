# Proyecto integrador: patrones, MVC y Facade

Este es un simulador narrativo de consola con datos ficticios y una semilla reproducible. No es un motor de videojuegos. No todos los patrones individuales intervienen en la partida integrada.

## Bottom-up

1. Estudia los patrones independientes que utiliza el integrador: Builder, Command, Adapter, Composite, Chain of Responsibility, Observer, Strategy, Decorator, Abstract Factory y Factory Method. Cada carpeta dispone de una guía local.
2. En infraestructura: `Bando.java`, `EstadoRehen.java`, `ObjetoVirtual.java`, `MapaPartida.java`, `Jugador.java`, `Equipo.java`, `Rehen.java`.
3. `EstadoPartida.java` depende del modelo, ConfiguracionSala y Command.
4. `VistaConsola.java` consulta el estado y presenta información.
5. `ControladorPartida.java` prepara y coordina el modelo, la vista y los patrones.
6. `facade/FachadaCounterStrike.java` ensambla la sesión.
7. `MainCounterStrike.java` es el cliente real de la fachada.

## Top-down

Bosqueja MainCounterStrike y jugarPartida; descubre qué necesitan la fachada y el controlador. Escribe las responsabilidades de EstadoPartida y VistaConsola antes de concretar el modelo. Implementa solo los patrones que el controlador o modelo utilizan, luego completa el cliente. El boceto inicial puede no compilar.

## Híbrido recomendado

Construye primero una sesión de una ronda con un modelo y una vista mínimos en una copia. Prueba marcador e historial. Después conecta la fachada, agrega el ciclo de rondas y conecta cada patrón cuando sea pertinente. El archivo final conserva los componentes de la biblioteca y el cliente reproducible original.

## Qué aprender de la arquitectura

MVC separa presentación, coordinación y estado; Facade simplifica la entrada, no sustituye MVC. No hay servidor, base de datos ni interfaz gráfica. La carpeta infraestructura es el nombre histórico del ejemplo, no una capa de persistencia.

![Arquitectura del proyecto](arquitectura.svg)

![Etapas de construcción](etapas.svg)

## Comprobación

Con semilla 42, el cliente termina con tres registros y marcador 2–1. La preparación inicial no ejecuta una ronda. Antes de comenzar otra, debe registrarse el resultado de la actual. Los clientes independientes se pueden ejecutar con las instrucciones de sus cabeceras.
