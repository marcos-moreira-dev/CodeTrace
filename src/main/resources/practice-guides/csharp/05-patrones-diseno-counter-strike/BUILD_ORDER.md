# Simulador integrador — C# 12 / .NET 8

## Preparación

Consulta DOMINIO.md. Conserva los directorios de la unidad y el namespace CodeTrace.CounterStrike. Todos los archivos pertenecen al mismo proyecto de consola; las carpetas no son proyectos .NET separados. Usa los constructores primarios, expresiones de colección y records de la referencia sin traducirlos a clases innecesarias.

## Bottom-up — partida principal

1. `command/Comandos.cs` — Marcador, IComando y SumarCt.
2. `infraestructura/Modelo.cs` — Jugador, ObjetoVirtual, Rehen, EstadoRehen y Partida.
3. `adapter/Ping.cs` — TelemetriaLegada, IVistaPing y AdaptadorPing.
4. `builder/Sala.cs` — Sala y Configurador.
5. `chain-of-responsibility/Cadena.cs` — Aviso, Manejador y Cadena.
6. `composite/Recursos.cs` — IRecurso y árbol de mapas.
7. `factory-method/Exportadores.cs` — Contrato de exportación y creadores.
8. `observer/MarcadorObservable.cs` — Evento de puntuación.
9. `strategy/Economia.cs` — Política intercambiable mediante Func<int,string>.
10. `infraestructura/VistaConsola.cs` — Presentar, Ficha, Marcador y Finalizar a partir del modelo.
11. `infraestructura/ControladorPartida.cs` — Coordinar sala, modelo, colaboradores y evento.
12. `facade/FachadaCounterStrike.cs` — Ensamblar controlador y vista.
13. Completar las cinco demos adicionales de la sección siguiente.
14. `MainCounterStrike.cs` — Punto de entrada único, fachada y selector de trece demos.

## Top-down

1. `MainCounterStrike.cs` — Bosquejar la entrada con o sin argumento.
2. `facade/FachadaCounterStrike.cs` — Definir JugarPartida.
3. `infraestructura/ControladorPartida.cs` — Bosquejar el contrato de Simular y el flujo de ronda.
4. `infraestructura/Modelo.cs` — Identificar entidades y reglas.
5. `infraestructura/VistaConsola.cs` — Definir el contrato concreto de presentación.
6. `command/Comandos.cs` — Resolver el marcador utilizado por el modelo.
7. `builder/Sala.cs` — Configuración de sala.
8. `adapter/Ping.cs` — Adaptación de unidad.
9. `composite/Recursos.cs` — Conteo de recursos.
10. `strategy/Economia.cs` — Política descriptiva.
11. `chain-of-responsibility/Cadena.cs` — Clasificación de avisos.
12. `observer/MarcadorObservable.cs` — Notificación tipada.
13. `factory-method/Exportadores.cs` — Reporte final.
14. `infraestructura/Modelo.cs` — Completar invariantes.
15. `infraestructura/ControladorPartida.cs` — Conectar las operaciones y suscripción/desuscripción.
16. `facade/FachadaCounterStrike.cs` — Completar composición.
17. Completar las cinco demos adicionales.
18. `MainCounterStrike.cs` — Verificar la partida y los trece argumentos.

Los bocetos pueden no compilar hasta completar todos los tipos referenciados. El selector utiliza delegados con referencias estáticas a los métodos de las demos: aun si no se ejecutan, todos sus archivos deben estar presentes al compilar MainCounterStrike.

## Demos adicionales

| Archivo | Concepto | Argumento |
|---|---|---|
| abstract-factory/FamiliasHud.cs | Familia de etiquetas coherentes | abstract-factory |
| decorator/Decoradores.cs | Envoltorios de avisos | decorator |
| factory/Chat.cs | Simple Factory | factory |
| strategy-puntuacion/Reglas.cs | Puntuación ficticia por funciones | strategy-puntuacion |
| template-method/Reportes.cs | Encabezado y detalle especializados | template-method |

Estos cinco archivos no son colaboradores directos de Simular. Los ocho módulos de patrones utilizados por la partida también exponen demostraciones, mediante los argumentos adapter, builder, chain-of-responsibility, command, composite, factory-method, observer y strategy. No hay un segundo Main ni una demo independiente de Facade.

## Híbrido

1. Reconstruir y comprobar Marcador y SumarCt; añadir el modelo de ronda.
2. Completar los módulos utilizados por el controlador y la vista.
3. Componer una sesión con la fachada.
4. Incorporar las demos adicionales y el selector completo; compilar y verificar la partida.

## Comprobación

Desde PowerShell, en una copia de la raíz de esta unidad, crea un proyecto temporal nuevo con el SDK .NET 8. Copia solo los .cs de este integrador, sin mezclar otros ejemplos.

```powershell
$dest = Join-Path $env:TEMP ("ct-cs-integrador-" + [guid]::NewGuid().ToString("N"))
dotnet new console -f net8.0 -o $dest
Remove-Item (Join-Path $dest "Program.cs")
Copy-Item -LiteralPath (Get-ChildItem -Recurse -File -Filter *.cs).FullName -Destination $dest
dotnet build $dest
dotnet run --project $dest --no-build
dotnet run --project $dest --no-build -- adapter
```

Las fuentes actuales tienen nombres de archivo distintos, comparten namespace y no requieren conservar las carpetas al copiarlas al proyecto temporal. Conserva el árbol original para estudiar sus responsabilidades. Detén la secuencia si falla un comando.

La partida termina CT 2 — T 1, Resultado: Gana CT, Créditos Astra: 1550 y Reporte: CT=2. El argumento adapter imprime Ping: 42 ms. El flujo es determinista.

## Arquitectura

![Relaciones de tipos del integrador](arquitectura.svg)

Las flechas muestran uso de tipos o llamadas, no importaciones entre namespaces distintos. El evento conecta la presentación con el marcador observable; el marcador autoritativo pertenece al modelo.
