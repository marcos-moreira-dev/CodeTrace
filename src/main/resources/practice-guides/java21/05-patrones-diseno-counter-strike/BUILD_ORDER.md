# Proyecto integrador: patrones, MVC y Facade — Java 21

## Dominio y alcance

El simulador narrativo de consola utiliza conceptos de un videojuego competitivo para estudiar patrones de diseño. Una sala fija el mapa y las rondas. Equipo agrupa jugadores de un mismo bando. Jugador conserva alias, vida, armadura, créditos e inventario de fichas virtuales; una compra se rechaza sin modificar el saldo cuando no hay créditos suficientes.

MapaPartida conserva etiquetas del escenario y duración de ronda. Rehen es un NPC con ficha, calma, integridad y progreso abstracto. Solo un jugador CT puede iniciar escolta de un objetivo RETENIDO; pasa a ESCOLTADO y alcanza RESCATADO cuando el progreso llega al 100 %. No se calculan posiciones ni trayectorias.

EstadoPartida compone el estado, reloj, marcador e historial. El inicio de cada ronda reinicia vida, armadura y objetivos, pero conserva economía, inventario, puntos e historial. Exige números de ronda consecutivos y que se haya registrado el resultado de la anterior. Solo admite una victoria por ronda; el historial guarda descripciones, no referencias a objetivos reiniciables. VistaConsola consulta y presenta el estado; el controlador coordina la sesión.

El controlador utiliza Random con semilla reproducible y una regla ficticia de desenlace menor que 60. Con 42, las rondas producen CT, T, CT. Astra inicia con 1600 créditos, recibe 300 por ronda y adquiere una ficha virtual por 950 en la segunda: saldo final 1550. La política económica describe un plan, no modifica dinero por sí sola. No hay motor de juego, red, simulación física, base de datos ni reglas oficiales.

## Preparación

La unidad contiene 79 fuentes, trece clientes locales de patrones, un cliente raíz, una fachada y diez clases de infraestructura. Conserva las rutas y declaraciones package. El directorio histórico infraestructura contiene modelo, vista y controlador; no es una capa de persistencia.

La partida principal utiliza diez patrones. Las demostraciones locales no son llamadas por MainCounterStrike. Los órdenes siguientes reconstruyen los colaboradores reales de la partida; al final se indican las fuentes adicionales que completan la biblioteca.

## Bottom-up — partida principal

1. `abstract-factory/EtiquetaMarcador.java` — Declarar dibujar para puntos.
2. `abstract-factory/EtiquetaInventario.java` — Declarar dibujar para inventario.
3. `abstract-factory/FabricaHud.java` — Declarar ambos métodos de creación.
4. `abstract-factory/MarcadorClaro.java` — Implementar marcador claro.
5. `abstract-factory/InventarioClaro.java` — Implementar inventario claro.
6. `abstract-factory/MarcadorOscuro.java` — Implementar marcador oscuro.
7. `abstract-factory/InventarioOscuro.java` — Implementar inventario oscuro.
8. `abstract-factory/FabricaHudClara.java` — Componer la familia clara.
9. `abstract-factory/FabricaHudOscura.java` — Componer la familia oscura.
10. `adapter/VistaPing.java` — Declarar mostrarPing.
11. `adapter/TelemetriaLegada.java` — Definir dato de origen.
12. `adapter/AdaptadorPing.java` — Implementar contrato y conversión.
13. `builder/ConfiguracionSala.java` — Definir record y constructor compacto.
14. `builder/ConfiguradorSala.java` — Definir opciones, métodos fluidos y construir.
15. `chain-of-responsibility/TipoAviso.java` — Definir categorías.
16. `chain-of-responsibility/AvisoRonda.java` — Definir record y validación.
17. `chain-of-responsibility/ManejadorAviso.java` — Definir enlazar, atender y delegar.
18. `chain-of-responsibility/ManejadorRescate.java` — Atender REHEN.
19. `chain-of-responsibility/ManejadorReconocimiento.java` — Atender RIVAL.
20. `chain-of-responsibility/ManejadorInventario.java` — Atender EQUIPAMIENTO.
21. `command/ComandoMarcador.java` — Declarar ejecutar y deshacer.
22. `command/MarcadorPartida.java` — Definir sumar, restar y consultar.
23. `command/SumarRondaCt.java` — Implementar el comando reversible.
24. `composite/RecursoMapa.java` — Declarar contar y tipos permitidos.
25. `composite/ArchivoMapa.java` — Definir hoja.
26. `composite/CarpetaMapa.java` — Definir hijos, agregar y contar.
27. `decorator/AvisoEquipo.java` — Declarar texto.
28. `decorator/AvisoBase.java` — Definir aviso original.
29. `decorator/DecoradorAviso.java` — Definir envoltorio abstracto.
30. `decorator/AvisoUrgente.java` — Implementar prefijo de urgencia.
31. `decorator/AvisoDeRonda.java` — Implementar prefijo de ronda.
32. `factory-method/ExportadorResultado.java` — Declarar exportar.
33. `factory-method/ExportadorTexto.java` — Implementar texto.
34. `factory-method/ExportadorCsv.java` — Implementar representación CSV.
35. `factory-method/CreadorReporte.java` — Definir flujo publicar y método de creación.
36. `factory-method/CreadorTexto.java` — Crear exportador de texto.
37. `factory-method/CreadorCsv.java` — Crear exportador CSV.
38. `observer/ObservadorPuntuacion.java` — Declarar actualizar.
39. `observer/MarcadorRonda.java` — Implementar suscribir y anotar.
40. `strategy/PoliticaCompra.java` — Declarar decidir.
41. `strategy/PoliticaEco.java` — Describir ahorro.
42. `strategy/PoliticaEquipo.java` — Describir asignación.
43. `strategy/GestorEconomia.java` — Implementar cambio de política y plan.
44. `infraestructura/Bando.java` — Definir CT y T.
45. `infraestructura/EstadoRehen.java` — Definir estados del objetivo.
46. `infraestructura/ObjetoVirtual.java` — Definir ficha y validar sus valores.
47. `infraestructura/MapaPartida.java` — Definir escenario y duración.
48. `infraestructura/Jugador.java` — Definir ficha, saldo, compra y reinicio.
49. `infraestructura/Equipo.java` — Agrupar jugadores del mismo bando.
50. `infraestructura/Rehen.java` — Definir ficha, reinicio, escolta y progreso.
51. `infraestructura/EstadoPartida.java` — Componer configuración, mapa, equipos, NPC, reloj, marcador e historial.
52. `infraestructura/VistaConsola.java` — Presentar estado y eventos sin modificarlo.
53. `infraestructura/ControladorPartida.java` — Preparar sesión y coordinar las rondas y patrones.
54. `facade/FachadaCounterStrike.java` — Crear vista y controlador con semilla; devolver modelo.
55. `MainCounterStrike.java` — Invocar la fachada con semilla 42.

## Top-down — partida principal

1. `MainCounterStrike.java` — Bosquejar entrada y semilla.
2. `facade/FachadaCounterStrike.java` — Definir jugarPartida(long) y resultado.
3. `infraestructura/ControladorPartida.java` — Bosquejar simular y el flujo de ronda.
4. `infraestructura/VistaConsola.java` — Definir presentación requerida.
5. `infraestructura/EstadoPartida.java` — Bosquejar estado e invariantes.
6. `infraestructura/Equipo.java` — Definir composición.
7. `infraestructura/Jugador.java` — Definir ficha y economía.
8. `infraestructura/Rehen.java` — Definir objetivo y transiciones.
9. `infraestructura/Bando.java` — Definir CT y T.
10. `infraestructura/EstadoRehen.java` — Definir estados del objetivo.
11. `infraestructura/ObjetoVirtual.java` — Definir ficha y validar sus valores.
12. `infraestructura/MapaPartida.java` — Definir escenario y duración.
13. `abstract-factory/FabricaHudOscura.java` — Componer la familia oscura.
14. `abstract-factory/FabricaHudClara.java` — Componer la familia clara.
15. `abstract-factory/InventarioOscuro.java` — Implementar inventario oscuro.
16. `abstract-factory/MarcadorOscuro.java` — Implementar marcador oscuro.
17. `abstract-factory/InventarioClaro.java` — Implementar inventario claro.
18. `abstract-factory/MarcadorClaro.java` — Implementar marcador claro.
19. `abstract-factory/FabricaHud.java` — Declarar ambos métodos de creación.
20. `abstract-factory/EtiquetaInventario.java` — Declarar dibujar para inventario.
21. `abstract-factory/EtiquetaMarcador.java` — Declarar dibujar para puntos.
22. `adapter/AdaptadorPing.java` — Implementar contrato y conversión.
23. `adapter/TelemetriaLegada.java` — Definir dato de origen.
24. `adapter/VistaPing.java` — Declarar mostrarPing.
25. `builder/ConfiguradorSala.java` — Definir opciones, métodos fluidos y construir.
26. `builder/ConfiguracionSala.java` — Definir record y constructor compacto.
27. `chain-of-responsibility/ManejadorInventario.java` — Atender EQUIPAMIENTO.
28. `chain-of-responsibility/ManejadorReconocimiento.java` — Atender RIVAL.
29. `chain-of-responsibility/ManejadorRescate.java` — Atender REHEN.
30. `chain-of-responsibility/ManejadorAviso.java` — Definir enlazar, atender y delegar.
31. `chain-of-responsibility/AvisoRonda.java` — Definir record y validación.
32. `chain-of-responsibility/TipoAviso.java` — Definir categorías.
33. `command/SumarRondaCt.java` — Implementar el comando reversible.
34. `command/MarcadorPartida.java` — Definir sumar, restar y consultar.
35. `command/ComandoMarcador.java` — Declarar ejecutar y deshacer.
36. `composite/CarpetaMapa.java` — Definir hijos, agregar y contar.
37. `composite/ArchivoMapa.java` — Definir hoja.
38. `composite/RecursoMapa.java` — Declarar contar y tipos permitidos.
39. `decorator/AvisoDeRonda.java` — Implementar prefijo de ronda.
40. `decorator/AvisoUrgente.java` — Implementar prefijo de urgencia.
41. `decorator/DecoradorAviso.java` — Definir envoltorio abstracto.
42. `decorator/AvisoBase.java` — Definir aviso original.
43. `decorator/AvisoEquipo.java` — Declarar texto.
44. `factory-method/CreadorCsv.java` — Crear exportador CSV.
45. `factory-method/CreadorTexto.java` — Crear exportador de texto.
46. `factory-method/CreadorReporte.java` — Definir flujo publicar y método de creación.
47. `factory-method/ExportadorCsv.java` — Implementar representación CSV.
48. `factory-method/ExportadorTexto.java` — Implementar texto.
49. `factory-method/ExportadorResultado.java` — Declarar exportar.
50. `observer/MarcadorRonda.java` — Implementar suscribir y anotar.
51. `observer/ObservadorPuntuacion.java` — Declarar actualizar.
52. `strategy/GestorEconomia.java` — Implementar cambio de política y plan.
53. `strategy/PoliticaEquipo.java` — Describir asignación.
54. `strategy/PoliticaEco.java` — Describir ahorro.
55. `strategy/PoliticaCompra.java` — Declarar decidir.
56. `infraestructura/EstadoPartida.java` — Completar reglas y registro.
57. `infraestructura/VistaConsola.java` — Completar presentación.
58. `infraestructura/ControladorPartida.java` — Conectar modelo, patrones y vista.
59. `facade/FachadaCounterStrike.java` — Completar composición.
60. `MainCounterStrike.java` — Comprobar una sesión completa.

Los bocetos pueden no compilar hasta completar las dependencias; no es el orden de compilación ni de ejecución. Dentro de cada patrón se puede consultar su guía local.

## Demostraciones y fuentes adicionales

- `abstract-factory/MainAbstractFactoryCS.java` — Abstract Factory; cliente local de un patrón que participa en la sesión.
- `adapter/MainAdapterCS.java` — Adapter; cliente local de un patrón que participa en la sesión.
- `builder/MainBuilderCS.java` — Builder; cliente local de un patrón que participa en la sesión.
- `chain-of-responsibility/MainCadenaCS.java` — Chain of Responsibility; cliente local de un patrón que participa en la sesión.
- `command/MainCommandCS.java` — Command; cliente local de un patrón que participa en la sesión.
- `composite/MainCompositeCS.java` — Composite; cliente local de un patrón que participa en la sesión.
- `decorator/MainDecoratorCS.java` — Decorator; cliente local de un patrón que participa en la sesión.
- `factory-method/MainFactoryMethodCS.java` — Factory Method; cliente local de un patrón que participa en la sesión.
- `factory/MainFactoryCS.java` — Fábrica simple; cliente de un patrón adicional que la sesión no necesita.
- `observer/MainObserverCS.java` — Observer; cliente local de un patrón que participa en la sesión.
- `strategy-puntuacion/MainPuntuacionCS.java` — Strategy de puntuación; cliente de un patrón adicional que la sesión no necesita.
- `strategy/MainStrategyCS.java` — Strategy de economía; cliente local de un patrón que participa en la sesión.
- `template-method/MainTemplateCS.java` — Template Method; cliente de un patrón adicional que la sesión no necesita.

Para reconstruir las fuentes que no son necesarias para la partida, sigue los órdenes locales de factory, strategy-puntuacion y template-method, y agrega observer/PantallaEspectador.java y los trece clientes locales. No hay selector de argumentos en el Main raíz.

## Híbrido

1. Preparar tipos, ConfiguracionSala y los colaboradores de Command necesarios para EstadoPartida.
2. Verificar el modelo de una ronda, el rechazo de una segunda victoria y la conservación de créditos.
3. Incorporar VistaConsola y los restantes patrones utilizados por el controlador.
4. Componer controlador y fachada; ejecutar tres rondas con semilla 42.
5. Estudiar las demostraciones restantes mediante sus clientes independientes.

## Arquitectura

MVC distingue estado, presentación y coordinación; Facade simplifica el punto de entrada. La vista Java es una clase concreta, a diferencia del contrato sustituible de TypeScript.

![Arquitectura del proyecto](arquitectura.svg)

![Etapas de construcción](etapas.svg)

Los diagramas distinguen colaboración y reconstrucción incremental, no orden de carga de clases. Antes del modelo completo deben existir ConfiguracionSala y Command.

## Comprobación

En PowerShell, desde una copia limpia de la raíz de esta unidad con JDK 21:

```powershell
$fuentes = (Get-ChildItem -Recurse -File -Filter *.java).FullName
javac --release 21 -encoding UTF-8 -d out $fuentes
java -cp out codetrace.practica.counterstrike.MainCounterStrike
```

Compila solo esta unidad; no mezcles otros proyectos o clientes temporales. Si javac falla, detén la secuencia. Los Main locales se ejecutan con sus nombres cualificados según sus guías.

Con semilla 42 se verifican tres registros y marcador CT 2 - 1 T; Resultado: Gana CT. La última actualización de estado de Astra muestra 1550 créditos; los reportes finales contienen CT=2. La salida completa incluye los eventos de cada ronda.
