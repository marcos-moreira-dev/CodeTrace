# Simulador integrador — Python 3.12

## Preparación

Consulta DOMINIO.md. Copia el árbol completo de esta unidad y conserva los directorios y sus archivos __init__.py (delimitan paquetes; no son programas clientes). Los nombres de abajo son relativos a la raíz de la unidad.

El programa integra patrones, MVC y Facade en un ejemplo de consola. Algunas demostraciones solo se cargan dinámicamente al elegir un argumento.

## Bottom-up — partida principal

1. `command/marcador.py` — Marcador y comando SumarCt.
2. `infraestructura/modelo.py` — Jugador, ObjetoVirtual, Rehen, EstadoRehen y Partida.
3. `adapter/ping.py` — Adaptar la telemetría ficticia de microsegundos a milisegundos.
4. `builder/sala.py` — Sala y Configurador.
5. `chain_of_responsibility/cadena.py` — Aviso y cadena de responsables.
6. `composite/mapas.py` — Mapa y Carpeta con conteo recursivo.
7. `factory_method/reportes.py` — Exportadores de resultados.
8. `observer/eventos.py` — Distribución de los puntos a callbacks.
9. `strategy/economia.py` — Políticas de texto para la economía virtual.
10. `infraestructura/vista.py` — Presentar ficha, marcador y resultado.
11. `infraestructura/controlador.py` — Crear la sesión, ejecutar tres rondas, cambiar el modelo y notificar la vista.
12. `facade/fachada.py` — Crear Controlador con VistaConsola y ofrecer jugar_partida().
13. `main.py` — Invocar la fachada y preparar el selector de demos.

## Top-down

1. `main.py` — Bosquejar el punto de entrada y selección de patrones.
2. `facade/fachada.py` — Definir la operación jugar_partida().
3. `infraestructura/controlador.py` — Bosquejar el flujo de la sesión.
4. `infraestructura/modelo.py` — Definir las entidades que cambia el controlador.
5. `infraestructura/vista.py` — Definir la presentación que necesita el controlador.
6. `command/marcador.py` — Completar el contrato de puntuación que utiliza el modelo.
7. `builder/sala.py` — Definir configuración de sala.
8. `adapter/ping.py` — Adaptar el dato de presentación.
9. `composite/mapas.py` — Representar recursos.
10. `strategy/economia.py` — Definir políticas de economía.
11. `chain_of_responsibility/cadena.py` — Definir clasificación de avisos.
12. `observer/eventos.py` — Definir notificación de puntos.
13. `factory_method/reportes.py` — Definir reporte final.
14. `infraestructura/modelo.py` — Completar reglas y reinicio.
15. `infraestructura/controlador.py` — Conectar colaboradores.
16. `facade/fachada.py` — Completar composición.
17. `main.py` — Verificar ejecución de la partida.

Los bosquejos pueden tener importaciones incompletas. No son el orden de importación del intérprete.

## Demos adicionales

Estos cinco módulos no intervienen directamente en Controlador.simular(). Pueden escribirse en cualquier orden una vez comprendido su concepto. El selector en main.py los importa al solicitarlos.

| Archivo | Demostración | Argumento |
|---|---|---|
| abstract_factory/familias.py | Familia coherente de presentaciones del HUD | abstract-factory |
| decorator/avisos.py | Composición de prefijos mediante funciones | decorator |
| factory/chat.py | Simple Factory de mensajes | factory |
| strategy_puntuacion/reglas.py | Reglas ficticias de puntos independientes | strategy-puntuacion |
| template_method/plantilla.py | Secuencia de reporte y pasos especializados | template-method |

Los otros ocho módulos de patrones de la partida también tienen demo(); usa el nombre del patrón según PATRONES en main.py. Facade no tiene demo independiente en ese selector. El programa importa la fachada al arrancar, por lo que incluso una demo seleccionada necesita que los módulos importados por ella estén presentes.

## Híbrido

1. Probar Marcador y SumarCt en una copia; comprobar ejecución y deshacer.
2. Incorporar el modelo y probar reinicio de ronda, compra virtual y registro del resultado.
3. Reconstruir la vista y los módulos de patrones utilizados por el controlador.
4. Componer controlador y fachada; comprobar una partida completa.
5. Añadir las cinco demos restantes y recorrer el selector de main.py.

## Comprobación

Con Python 3.12, ejecuta desde esta unidad `python -B main.py`. Para probar una demostración concreta: `python -B main.py adapter` (debe imprimir Ping: 42 ms). No se generan __pycache__ con -B.

La partida completa termina con Gana CT, marcador 2-1, Créditos Astra: 1550 y Reporte: CT=2. Los desenlaces son fijos, no aleatorios en esta implementación.

## Relaciones de arquitectura

![Dependencias del integrador](arquitectura.svg)

Las flechas muestran dependencias de importación; la vista se inyecta como objeto en el controlador y sus métodos se invocan durante la simulación. No representan el orden de escritura ni una comunicación de red.
