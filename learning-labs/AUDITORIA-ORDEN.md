# Auditoría estructural del catálogo v15
Base: dd176dc36359815af839063203ac25e6d361cc0c. 1037 referencias; 567 carpetas físicas; 343 multiarchivo y 224 de un archivo. Una carpeta física no siempre equivale a una unidad (por ejemplo, los subpaquetes de un integrador). Clasificación por agrupación de rutas; no se ha inspeccionado la semántica de cada fuente. Para guías definitivas leer los archivos, establecer contratos, dependencias y comandos, y probar cada orden. No deducir el orden de la lista alfabética.

| Carpeta | Archivos | Prioridad | Inventario (no orden de creación) |
| --- | ---: | --- | --- |
| `c/01-fundamentos/bits-y-mascaras` | 1 | Secuencia interna breve | `bits_y_mascaras.c` |
| `c/01-fundamentos/callbacks-y-funciones` | 1 | Secuencia interna breve | `callbacks_y_funciones.c` |
| `c/01-fundamentos/compilacion-y-enlazado/biblioteca-estatica-dinamica` | 4 | Guía local necesaria | `compilar.sh`, `main.c`, `operaciones.c`, `operaciones.h` |
| `c/01-fundamentos/funciones` | 1 | Secuencia interna breve | `arreglos.c` |
| `c/01-fundamentos/punteros-dobles` | 1 | Secuencia interna breve | `punteros_dobles.c` |
| `c/01-fundamentos/punteros-y-memoria` | 1 | Secuencia interna breve | `punteros_y_memoria.c` |
| `c/01-fundamentos/qsort-callbacks` | 1 | Secuencia interna breve | `qsort_callbacks.c` |
| `c/01-fundamentos/realloc-vector` | 1 | Secuencia interna breve | `realloc_vector.c` |
| `c/01-fundamentos/sintaxis` | 1 | Secuencia interna breve | `variables.c` |
| `c/01-fundamentos/structs-y-enums` | 1 | Secuencia interna breve | `structs_y_enums.c` |
| `c/02-estructuras-datos/cola-circular` | 1 | Secuencia interna breve | `cola_circular.c` |
| `c/02-estructuras-datos/lista-enlazada` | 1 | Secuencia interna breve | `lista_enlazada.c` |
| `c/02-estructuras-datos/pila-capacidad-fija` | 1 | Secuencia interna breve | `Pila.c` |
| `c/02-estructuras-datos/pila` | 3 | Guía local necesaria | `main.c`, `pila.c`, `pila.h` |
| `c/02-estructuras-datos/tabla-hash` | 1 | Secuencia interna breve | `tabla_hash.c` |
| `c/03-algoritmos/bfs-matriz` | 1 | Secuencia interna breve | `bfs_matriz.c` |
| `c/03-algoritmos/busqueda-binaria-basica` | 1 | Secuencia interna breve | `BusquedaBinaria.c` |
| `c/03-algoritmos/busqueda-binaria` | 1 | Secuencia interna breve | `busqueda_binaria.c` |
| `c/03-algoritmos/cuatro-reinas` | 1 | Secuencia interna breve | `cuatro_reinas.c` |
| `c/03-algoritmos/euclides` | 1 | Secuencia interna breve | `Euclides.c` |
| `c/03-algoritmos/merge-sort` | 1 | Secuencia interna breve | `merge_sort.c` |
| `c/03-algoritmos/mochila-01` | 1 | Secuencia interna breve | `mochila_01.c` |
| `c/04-patrones-diseno/observer/basico` | 1 | Secuencia interna breve | `Observer.c` |
| `c/04-patrones-diseno/observer` | 3 | Guía local necesaria | `main.c`, `Observer.c`, `Observer.h` |
| `cmd/01-fundamentos/composicion/subrutinas` | 2 | Guía local necesaria | `funciones.cmd`, `main.cmd` |
| `cmd/01-fundamentos/control` | 1 | Secuencia interna breve | `condiciones.cmd` |
| `cmd/01-fundamentos/expansion-retardada` | 1 | Secuencia interna breve | `expansion_retardada.cmd` |
| `cmd/01-fundamentos/flujos` | 1 | Secuencia interna breve | `callbacks.cmd` |
| `cmd/01-fundamentos/for-f-registros` | 1 | Secuencia interna breve | `for_f_registros.cmd` |
| `cmd/01-fundamentos/funciones` | 1 | Secuencia interna breve | `subrutinas.cmd` |
| `cmd/01-fundamentos/sintaxis` | 1 | Secuencia interna breve | `variables.cmd` |
| `cmd/01-fundamentos/subrutinas` | 1 | Secuencia interna breve | `subrutinas.cmd` |
| `cmd/03-algoritmos/contar` | 1 | Secuencia interna breve | `contar.cmd` |
| `cmd/03-algoritmos/conteo` | 1 | Secuencia interna breve | `conteo.cmd` |
| `cmd/03-algoritmos/euclides` | 1 | Secuencia interna breve | `euclides.cmd` |
| `cmd/03-algoritmos/maximo-iterativo` | 1 | Secuencia interna breve | `maximo_iterativo.cmd` |
| `cpp/01-fundamentos/compilacion-y-enlazado/biblioteca-estatica-dinamica` | 4 | Guía local necesaria | `compilar.sh`, `main.cpp`, `operaciones.cpp`, `operaciones.hpp` |
| `cpp/01-fundamentos/lambdas-y-stl` | 1 | Secuencia interna breve | `lambdas_y_stl.cpp` |
| `cpp/01-fundamentos/objetos` | 1 | Secuencia interna breve | `clase.cpp` |
| `cpp/01-fundamentos/optional-variant` | 1 | Secuencia interna breve | `optional_variant.cpp` |
| `cpp/01-fundamentos/raii-y-propiedad` | 1 | Secuencia interna breve | `raii_y_propiedad.cpp` |
| `cpp/01-fundamentos/semantica-movimiento` | 1 | Secuencia interna breve | `semantica_movimiento.cpp` |
| `cpp/01-fundamentos/sintaxis` | 1 | Secuencia interna breve | `tipos.cpp` |
| `cpp/01-fundamentos/span-y-iteradores` | 1 | Secuencia interna breve | `span_y_iteradores.cpp` |
| `cpp/01-fundamentos/templates-y-concepts` | 1 | Secuencia interna breve | `templates_y_concepts.cpp` |
| `cpp/02-estructuras-datos/arbol-avl` | 2 | Guía local necesaria | `ArbolAVL.hpp`, `main.cpp` |
| `cpp/02-estructuras-datos/arbol-bst` | 3 | Guía local necesaria | `arbol_bst.cpp`, `ArbolBST.hpp`, `main.cpp` |
| `cpp/02-estructuras-datos/cola-enlazada` | 2 | Guía local necesaria | `ColaEnlazada.hpp`, `main.cpp` |
| `cpp/02-estructuras-datos/cola-prioridad` | 1 | Secuencia interna breve | `cola_prioridad.cpp` |
| `cpp/02-estructuras-datos/deque` | 2 | Guía local necesaria | `DequeCurso.hpp`, `main.cpp` |
| `cpp/02-estructuras-datos/grafo-adyacencia` | 1 | Secuencia interna breve | `grafo_adyacencia.cpp` |
| `cpp/02-estructuras-datos/grafos/ponderados` | 2 | Guía local necesaria | `GrafoPonderado.hpp`, `main.cpp` |
| `cpp/02-estructuras-datos/heap-maximo` | 2 | Guía local necesaria | `HeapMaximo.hpp`, `main.cpp` |
| `cpp/02-estructuras-datos/linked-list/circular` | 2 | Guía local necesaria | `ListaCircular.hpp`, `main.cpp` |
| `cpp/02-estructuras-datos/linked-list/doble-circular` | 2 | Guía local necesaria | `ListaDobleCircular.hpp`, `main.cpp` |
| `cpp/02-estructuras-datos/linked-list/doble` | 2 | Guía local necesaria | `ListaDoble.hpp`, `main.cpp` |
| `cpp/02-estructuras-datos/linked-list/simple` | 2 | Guía local necesaria | `ListaSimple.hpp`, `main.cpp` |
| `cpp/02-estructuras-datos/pila` | 2 | Guía local necesaria | `main.cpp`, `Pila.hpp` |
| `cpp/02-estructuras-datos/tabla-hash/direccionamiento-abierto` | 2 | Guía local necesaria | `HashAbierto.hpp`, `main.cpp` |
| `cpp/02-estructuras-datos/trie` | 2 | Guía local necesaria | `main.cpp`, `Trie.hpp` |
| `cpp/02-estructuras-datos/union-find` | 2 | Guía local necesaria | `main.cpp`, `UnionFind.hpp` |
| `cpp/03-algoritmos/bfs-dfs` | 1 | Secuencia interna breve | `bfs_dfs.cpp` |
| `cpp/03-algoritmos/busqueda-binaria-stl` | 1 | Secuencia interna breve | `busqueda_binaria_stl.cpp` |
| `cpp/03-algoritmos/busqueda-binaria` | 1 | Secuencia interna breve | `BusquedaBinaria.cpp` |
| `cpp/03-algoritmos/busqueda-rangos` | 3 | Guía local necesaria | `LimitesOrdenados.cpp`, `LimitesOrdenados.hpp`, `main.cpp` |
| `cpp/03-algoritmos/cuatro-reinas` | 1 | Secuencia interna breve | `cuatro_reinas.cpp` |
| `cpp/03-algoritmos/dijkstra` | 1 | Secuencia interna breve | `Dijkstra.cpp` |
| `cpp/03-algoritmos/euclides` | 1 | Secuencia interna breve | `Euclides.cpp` |
| `cpp/03-algoritmos/grafos/expansion-minima` | 1 | Secuencia interna breve | `kruskal.cpp` |
| `cpp/03-algoritmos/grafos/floyd-warshall` | 1 | Secuencia interna breve | `floyd_warshall.cpp` |
| `cpp/03-algoritmos/grafos/topologico` | 1 | Secuencia interna breve | `kahn.cpp` |
| `cpp/03-algoritmos/merge-sort` | 1 | Secuencia interna breve | `merge_sort.cpp` |
| `cpp/03-algoritmos/mochila-01` | 1 | Secuencia interna breve | `mochila_01.cpp` |
| `cpp/03-algoritmos/ordenamientos/comparativa-cinco` | 3 | Guía local necesaria | `main.cpp`, `Ordenamientos.cpp`, `Ordenamientos.hpp` |
| `cpp/03-algoritmos/ordenamientos/insercion-binaria` | 3 | Guía local necesaria | `InsercionBinaria.cpp`, `InsercionBinaria.hpp`, `main.cpp` |
| `cpp/04-patrones-diseno/abstract-factory/tema-consola` | 3 | Guía local necesaria | `Familias.cpp`, `Familias.hpp`, `main.cpp` |
| `cpp/04-patrones-diseno/adapter/unidades` | 3 | Guía local necesaria | `adapter_unidades.cpp`, `main.cpp`, `Sensores.hpp` |
| `cpp/04-patrones-diseno/builder/solicitud` | 3 | Guía local necesaria | `main.cpp`, `Solicitud.cpp`, `Solicitud.hpp` |
| `cpp/04-patrones-diseno/command/deshacer` | 3 | Guía local necesaria | `Comandos.cpp`, `Comandos.hpp`, `main.cpp` |
| `cpp/04-patrones-diseno/composite/arbol-archivos` | 3 | Guía local necesaria | `Elementos.cpp`, `Elementos.hpp`, `main.cpp` |
| `cpp/04-patrones-diseno/decorator/notificaciones` | 3 | Guía local necesaria | `decorator_notificaciones.cpp`, `main.cpp`, `Notificadores.hpp` |
| `cpp/04-patrones-diseno/factory-method/exportadores` | 3 | Guía local necesaria | `Exportadores.cpp`, `Exportadores.hpp`, `main.cpp` |
| `cpp/04-patrones-diseno/observer/basico` | 1 | Secuencia interna breve | `Observer.cpp` |
| `cpp/04-patrones-diseno/observer` | 3 | Guía local necesaria | `CentroEventos.hpp`, `IObservador.hpp`, `main.cpp` |
| `cpp/04-patrones-diseno/strategy` | 3 | Guía local necesaria | `estrategia.hpp`, `estrategias.cpp`, `main.cpp` |
| `cpp/04-patrones-diseno/template-method/reportes` | 3 | Guía local necesaria | `main.cpp`, `Reportes.cpp`, `Reportes.hpp` |
| `cpp/05-patrones-diseno-counter-strike/abstract-factory` | 2 | Guía local necesaria | `FamiliasHud.cpp`, `FamiliasHud.hpp` |
| `cpp/05-patrones-diseno-counter-strike/adapter` | 2 | Guía local necesaria | `Ping.cpp`, `Ping.hpp` |
| `cpp/05-patrones-diseno-counter-strike/builder` | 2 | Guía local necesaria | `Sala.cpp`, `Sala.hpp` |
| `cpp/05-patrones-diseno-counter-strike/chain-of-responsibility` | 2 | Guía local necesaria | `Cadena.cpp`, `Cadena.hpp` |
| `cpp/05-patrones-diseno-counter-strike/command` | 2 | Guía local necesaria | `Comandos.cpp`, `Comandos.hpp` |
| `cpp/05-patrones-diseno-counter-strike/composite` | 2 | Guía local necesaria | `Recursos.cpp`, `Recursos.hpp` |
| `cpp/05-patrones-diseno-counter-strike/decorator` | 2 | Guía local necesaria | `Avisos.cpp`, `Avisos.hpp` |
| `cpp/05-patrones-diseno-counter-strike/facade` | 2 | Guía local necesaria | `Fachada.cpp`, `Fachada.hpp` |
| `cpp/05-patrones-diseno-counter-strike/factory-method` | 2 | Guía local necesaria | `Exportadores.cpp`, `Exportadores.hpp` |
| `cpp/05-patrones-diseno-counter-strike/factory` | 2 | Guía local necesaria | `Chat.cpp`, `Chat.hpp` |
| `cpp/05-patrones-diseno-counter-strike/infraestructura` | 6 | Guía local necesaria | `Controlador.cpp`, `Controlador.hpp`, `Modelo.cpp`, `Modelo.hpp`, `Vista.cpp`, `Vista.hpp` |
| `cpp/05-patrones-diseno-counter-strike` | 1 | Secuencia interna breve | `main.cpp` |
| `cpp/05-patrones-diseno-counter-strike/observer` | 2 | Guía local necesaria | `MarcadorObservable.cpp`, `MarcadorObservable.hpp` |
| `cpp/05-patrones-diseno-counter-strike/strategy-puntuacion` | 2 | Guía local necesaria | `Reglas.cpp`, `Reglas.hpp` |
| `cpp/05-patrones-diseno-counter-strike/strategy` | 2 | Guía local necesaria | `Economia.cpp`, `Economia.hpp` |
| `cpp/05-patrones-diseno-counter-strike/template-method` | 2 | Guía local necesaria | `Reportes.cpp`, `Reportes.hpp` |
| `csharp/01-fundamentos/async-tasks` | 1 | Secuencia interna breve | `async_tasks.cs` |
| `csharp/01-fundamentos/eventos-y-delegados` | 1 | Secuencia interna breve | `eventos_y_delegados.cs` |
| `csharp/01-fundamentos/excepciones-propias` | 2 | Guía local necesaria | `Inventario.cs`, `MainExcepciones.cs` |
| `csharp/01-fundamentos/linq` | 1 | Secuencia interna breve | `linq.cs` |
| `csharp/01-fundamentos/nullable-records` | 1 | Secuencia interna breve | `nullable_records.cs` |
| `csharp/01-fundamentos/objetos` | 1 | Secuencia interna breve | `Persona.cs` |
| `csharp/01-fundamentos/sintaxis` | 1 | Secuencia interna breve | `Tipos.cs` |
| `csharp/01-fundamentos/yield-iteradores` | 1 | Secuencia interna breve | `yield_iteradores.cs` |
| `csharp/02-estructuras-datos/arbol-avl` | 2 | Guía local necesaria | `ArbolAVL.cs`, `MainArbolAVL.cs` |
| `csharp/02-estructuras-datos/arbol-bst` | 2 | Guía local necesaria | `ArbolBST.cs`, `MainArbolBST.cs` |
| `csharp/02-estructuras-datos/cola-circular` | 2 | Guía local necesaria | `ColaCircular.cs`, `MainColaCircular.cs` |
| `csharp/02-estructuras-datos/cola-enlazada` | 2 | Guía local necesaria | `ColaEnlazada.cs`, `MainColaEnlazada.cs` |
| `csharp/02-estructuras-datos/deque` | 2 | Guía local necesaria | `DequeCurso.cs`, `MainDeque.cs` |
| `csharp/02-estructuras-datos/grafos/ponderados` | 2 | Guía local necesaria | `GrafoPonderado.cs`, `MainGrafoPonderado.cs` |
| `csharp/02-estructuras-datos/grafos/representacion` | 2 | Guía local necesaria | `Grafo.cs`, `MainGrafo.cs` |
| `csharp/02-estructuras-datos/heap-maximo` | 2 | Guía local necesaria | `HeapMaximo.cs`, `MainHeapMaximo.cs` |
| `csharp/02-estructuras-datos/heap-prioridades` | 1 | Secuencia interna breve | `heap_prioridades.cs` |
| `csharp/02-estructuras-datos/linked-list/circular` | 2 | Guía local necesaria | `ListaCircular.cs`, `MainListaCircular.cs` |
| `csharp/02-estructuras-datos/linked-list/doble-circular` | 2 | Guía local necesaria | `ListaDobleCircular.cs`, `MainListaDobleCircular.cs` |
| `csharp/02-estructuras-datos/linked-list/doble` | 2 | Guía local necesaria | `ListaDoble.cs`, `MainListaDoble.cs` |
| `csharp/02-estructuras-datos/linked-list/simple` | 2 | Guía local necesaria | `ListaSimple.cs`, `MainListaSimple.cs` |
| `csharp/02-estructuras-datos/pila` | 2 | Guía local necesaria | `MainPila.cs`, `Pila.cs` |
| `csharp/02-estructuras-datos/tabla-hash/direccionamiento-abierto` | 2 | Guía local necesaria | `HashAbierto.cs`, `MainHashAbierto.cs` |
| `csharp/02-estructuras-datos/tabla-hash` | 2 | Guía local necesaria | `MainTablaHash.cs`, `TablaHash.cs` |
| `csharp/02-estructuras-datos/trie` | 2 | Guía local necesaria | `MainTrie.cs`, `Trie.cs` |
| `csharp/02-estructuras-datos/union-find` | 2 | Guía local necesaria | `MainUnionFind.cs`, `UnionFind.cs` |
| `csharp/03-algoritmos/bfs-grafo` | 1 | Secuencia interna breve | `bfs_grafo.cs` |
| `csharp/03-algoritmos/busqueda-binaria-basica` | 1 | Secuencia interna breve | `BusquedaBinaria.cs` |
| `csharp/03-algoritmos/busqueda-binaria` | 1 | Secuencia interna breve | `busqueda_binaria.cs` |
| `csharp/03-algoritmos/busqueda-rangos` | 2 | Guía local necesaria | `LimitesOrdenados.cs`, `MainLimitesOrdenados.cs` |
| `csharp/03-algoritmos/euclides` | 1 | Secuencia interna breve | `Euclides.cs` |
| `csharp/03-algoritmos/mochila-01` | 1 | Secuencia interna breve | `mochila_01.cs` |
| `csharp/03-algoritmos/ordenamientos/comparativa-cinco` | 2 | Guía local necesaria | `MainOrdenamientos.cs`, `Ordenadores.cs` |
| `csharp/03-algoritmos/ordenamientos/insercion-binaria` | 2 | Guía local necesaria | `InsercionBinaria.cs`, `MainInsercionBinaria.cs` |
| `csharp/04-patrones-diseno/abstract-factory/tema-consola` | 2 | Guía local necesaria | `Familias.cs`, `MainAbstractFactory.cs` |
| `csharp/04-patrones-diseno/adapter/sensores` | 2 | Guía local necesaria | `MainAdapter.cs`, `Sensores.cs` |
| `csharp/04-patrones-diseno/adapter/unidades` | 1 | Secuencia interna breve | `adapter_unidades.cs` |
| `csharp/04-patrones-diseno/builder/solicitud` | 2 | Guía local necesaria | `MainBuilder.cs`, `Solicitud.cs` |
| `csharp/04-patrones-diseno/command/deshacer` | 2 | Guía local necesaria | `Comandos.cs`, `MainCommand.cs` |
| `csharp/04-patrones-diseno/composite/arbol-archivos` | 2 | Guía local necesaria | `Elementos.cs`, `MainComposite.cs` |
| `csharp/04-patrones-diseno/decorator/notificaciones` | 2 | Guía local necesaria | `MainDecorator.cs`, `Notificadores.cs` |
| `csharp/04-patrones-diseno/factory-method/exportadores` | 2 | Guía local necesaria | `Exportadores.cs`, `MainFactoryMethod.cs` |
| `csharp/04-patrones-diseno/observer/basico` | 1 | Secuencia interna breve | `Observer.cs` |
| `csharp/04-patrones-diseno/observer` | 3 | Guía local necesaria | `CentroEventos.cs`, `Demo.cs`, `Observador.cs` |
| `csharp/04-patrones-diseno/observer/eventos` | 2 | Guía local necesaria | `EmisorPedidos.cs`, `MainObserver.cs` |
| `csharp/04-patrones-diseno/strategy/tarifas` | 2 | Guía local necesaria | `MainStrategy.cs`, `Tarifas.cs` |
| `csharp/04-patrones-diseno/template-method/reportes` | 2 | Guía local necesaria | `MainTemplateMethod.cs`, `Reportes.cs` |
| `csharp/05-patrones-diseno-counter-strike/abstract-factory` | 1 | Secuencia interna breve | `FamiliasHud.cs` |
| `csharp/05-patrones-diseno-counter-strike/adapter` | 1 | Secuencia interna breve | `Ping.cs` |
| `csharp/05-patrones-diseno-counter-strike/builder` | 1 | Secuencia interna breve | `Sala.cs` |
| `csharp/05-patrones-diseno-counter-strike/chain-of-responsibility` | 1 | Secuencia interna breve | `Cadena.cs` |
| `csharp/05-patrones-diseno-counter-strike/command` | 1 | Secuencia interna breve | `Comandos.cs` |
| `csharp/05-patrones-diseno-counter-strike/composite` | 1 | Secuencia interna breve | `Recursos.cs` |
| `csharp/05-patrones-diseno-counter-strike/decorator` | 1 | Secuencia interna breve | `Decoradores.cs` |
| `csharp/05-patrones-diseno-counter-strike/facade` | 1 | Secuencia interna breve | `FachadaCounterStrike.cs` |
| `csharp/05-patrones-diseno-counter-strike/factory-method` | 1 | Secuencia interna breve | `Exportadores.cs` |
| `csharp/05-patrones-diseno-counter-strike/factory` | 1 | Secuencia interna breve | `Chat.cs` |
| `csharp/05-patrones-diseno-counter-strike/infraestructura` | 3 | Guía local necesaria | `ControladorPartida.cs`, `Modelo.cs`, `VistaConsola.cs` |
| `csharp/05-patrones-diseno-counter-strike` | 1 | Secuencia interna breve | `MainCounterStrike.cs` |
| `csharp/05-patrones-diseno-counter-strike/observer` | 1 | Secuencia interna breve | `MarcadorObservable.cs` |
| `csharp/05-patrones-diseno-counter-strike/strategy-puntuacion` | 1 | Secuencia interna breve | `Reglas.cs` |
| `csharp/05-patrones-diseno-counter-strike/strategy` | 1 | Secuencia interna breve | `Economia.cs` |
| `csharp/05-patrones-diseno-counter-strike/template-method` | 1 | Secuencia interna breve | `Reportes.cs` |
| `go/01-fundamentos/errores-y-defer` | 1 | Secuencia interna breve | `errores_y_defer.go` |
| `go/01-fundamentos/funciones` | 1 | Secuencia interna breve | `control.go` |
| `go/01-fundamentos/goroutines-canales` | 1 | Secuencia interna breve | `goroutines_canales.go` |
| `go/01-fundamentos/interfaces-implicitas` | 1 | Secuencia interna breve | `interfaces_implicitas.go` |
| `go/01-fundamentos/sintaxis` | 1 | Secuencia interna breve | `variables.go` |
| `go/01-fundamentos/slices-y-capacidad` | 1 | Secuencia interna breve | `slices_y_capacidad.go` |
| `go/02-estructuras-datos/heap-minimo` | 1 | Secuencia interna breve | `heap_minimo.go` |
| `go/02-estructuras-datos/pila` | 1 | Secuencia interna breve | `Pila.go` |
| `go/03-algoritmos/bfs-grafo` | 1 | Secuencia interna breve | `bfs_grafo.go` |
| `go/03-algoritmos/busqueda-binaria-basica` | 1 | Secuencia interna breve | `BusquedaBinaria.go` |
| `go/03-algoritmos/busqueda-binaria` | 1 | Secuencia interna breve | `busqueda_binaria.go` |
| `go/03-algoritmos/euclides` | 1 | Secuencia interna breve | `Euclides.go` |
| `go/03-algoritmos/mochila-01` | 1 | Secuencia interna breve | `mochila_01.go` |
| `go/04-patrones-diseno/factory-method` | 3 | Guía local necesaria | `exportador.go`, `fabrica.go`, `main.go` |
| `go/04-patrones-diseno/observer/basico` | 1 | Secuencia interna breve | `Observer.go` |
| `java21/01-fundamentos/archivos-y-nio` | 1 | Secuencia interna breve | `ArchivosYNio.java` |
| `java21/01-fundamentos/colecciones-e-iteradores` | 1 | Secuencia interna breve | `ColeccionesEIteradores.java` |
| `java21/01-fundamentos/comparadores` | 1 | Secuencia interna breve | `ComparadoresEncadenados.java` |
| `java21/01-fundamentos/concurrencia-virtual` | 1 | Secuencia interna breve | `ConcurrenciaVirtual.java` |
| `java21/01-fundamentos/excepciones-y-recursos` | 1 | Secuencia interna breve | `ExcepcionesYRecursos.java` |
| `java21/01-fundamentos/excepciones/checked-personalizada` | 3 | Guía local necesaria | `Cuenta.java`, `MainExcepcionChecked.java`, `SaldoInsuficienteException.java` |
| `java21/01-fundamentos/excepciones/recursos-y-suppressed` | 2 | Guía local necesaria | `MainRecursosYSuppressed.java`, `RecursoDemostrativo.java` |
| `java21/01-fundamentos/excepciones/unchecked-dominio` | 3 | Guía local necesaria | `Inventario.java`, `MainExcepcionUnchecked.java`, `StockInsuficienteException.java` |
| `java21/01-fundamentos/funciones` | 5 | Guía local necesaria | `Callbacks.java`, `Excepciones.java`, `Lambdas.java`, `Receptor.java`, `ReferenciasYCallbacks.java` |
| `java21/01-fundamentos/genericos-y-contratos` | 1 | Secuencia interna breve | `GenericosYContratos.java` |
| `java21/01-fundamentos/optional-y-resultados` | 1 | Secuencia interna breve | `OptionalYResultados.java` |
| `java21/01-fundamentos/records-y-enums` | 3 | Guía local necesaria | `Estado.java`, `Pedido.java`, `RecordsYEnums.java` |
| `java21/01-fundamentos/sintaxis` | 2 | Guía local necesaria | `Control.java`, `Tipos.java` |
| `java21/01-fundamentos/streams` | 1 | Secuencia interna breve | `StreamsYFiltros.java` |
| `java21/01-fundamentos/tipos` | 2 | Guía local necesaria | `Contrato.java`, `Persona.java` |
| `java21/02-estructuras-datos/arbol-avl` | 2 | Guía local necesaria | `ArbolAVL.java`, `MainArbolAVL.java` |
| `java21/02-estructuras-datos/arbol-bst` | 2 | Guía local necesaria | `ArbolBusqueda.java`, `MainArbol.java` |
| `java21/02-estructuras-datos/arreglo-dinamico` | 2 | Guía local necesaria | `MainVector.java`, `VectorEnteros.java` |
| `java21/02-estructuras-datos/cola-circular` | 2 | Guía local necesaria | `ColaCircular.java`, `MainColaCircular.java` |
| `java21/02-estructuras-datos/cola-enlazada` | 2 | Guía local necesaria | `ColaEnlazada.java`, `MainColaEnlazada.java` |
| `java21/02-estructuras-datos/deque` | 2 | Guía local necesaria | `DequeEnlazado.java`, `MainDeque.java` |
| `java21/02-estructuras-datos/grafos/genericos` | 3 | Guía local necesaria | `GrafoGenerico.java`, `MainGrafoGenerico.java`, `Vertice.java` |
| `java21/02-estructuras-datos/grafos` | 2 | Guía local necesaria | `GrafoNoPonderado.java`, `MainGrafo.java` |
| `java21/02-estructuras-datos/grafos/ponderados` | 2 | Guía local necesaria | `GrafoPonderado.java`, `MainGrafoPonderado.java` |
| `java21/02-estructuras-datos/grafos/representaciones` | 3 | Guía local necesaria | `ListaAdyacencia.java`, `MainRepresentaciones.java`, `MatrizAdyacencia.java` |
| `java21/02-estructuras-datos/grafos/tipos` | 3 | Guía local necesaria | `Grafo.java`, `MainTiposGrafo.java`, `Orientacion.java` |
| `java21/02-estructuras-datos/heap-maximo` | 2 | Guía local necesaria | `HeapMaximo.java`, `MainHeapMaximo.java` |
| `java21/02-estructuras-datos/heaps` | 2 | Guía local necesaria | `MainColaPrioridad.java`, `MinHeapDidactico.java` |
| `java21/02-estructuras-datos/linked-list/circular` | 2 | Guía local necesaria | `ListaCircular.java`, `MainListaCircular.java` |
| `java21/02-estructuras-datos/linked-list/doble-circular` | 2 | Guía local necesaria | `ListaDobleCircular.java`, `MainListaDobleCircular.java` |
| `java21/02-estructuras-datos/linked-list/doble` | 2 | Guía local necesaria | `ListaDoble.java`, `MainListaDoble.java` |
| `java21/02-estructuras-datos/linked-list/simple` | 2 | Guía local necesaria | `ListaSimple.java`, `MainListaSimple.java` |
| `java21/02-estructuras-datos/pila` | 2 | Guía local necesaria | `MainPila.java`, `Pila.java` |
| `java21/02-estructuras-datos/tabla-hash/direccionamiento-abierto` | 2 | Guía local necesaria | `HashAbierto.java`, `MainHashAbierto.java` |
| `java21/02-estructuras-datos/tabla-hash` | 2 | Guía local necesaria | `MainHash.java`, `TablaHash.java` |
| `java21/02-estructuras-datos/trie` | 2 | Guía local necesaria | `MainTrie.java`, `Trie.java` |
| `java21/02-estructuras-datos/union-find` | 2 | Guía local necesaria | `MainUnionFind.java`, `UnionFind.java` |
| `java21/03-algoritmos/backtracking` | 1 | Secuencia interna breve | `CuatroReinas.java` |
| `java21/03-algoritmos/busqueda-binaria` | 2 | Guía local necesaria | `BusquedaBinaria.java`, `MainBusquedaBinaria.java` |
| `java21/03-algoritmos/busqueda-rangos` | 2 | Guía local necesaria | `LimitesOrdenados.java`, `MainLimitesOrdenados.java` |
| `java21/03-algoritmos/dijkstra` | 1 | Secuencia interna breve | `Dijkstra.java` |
| `java21/03-algoritmos/euclides` | 1 | Secuencia interna breve | `Euclides.java` |
| `java21/03-algoritmos/grafos/caminos-minimos` | 4 | Guía local necesaria | `CaminosMinimos.java`, `GrafoPesado.java`, `MainCaminosMinimos.java`, `MainCasosLimite.java` |
| `java21/03-algoritmos/grafos/componentes-fuertes` | 2 | Guía local necesaria | `ComponentesFuertes.java`, `MainComponentesFuertes.java` |
| `java21/03-algoritmos/grafos/expansion-minima` | 3 | Guía local necesaria | `ExpansionMinima.java`, `MainExpansionMinima.java`, `UnionFind.java` |
| `java21/03-algoritmos/grafos/recorridos/caminos-sin-peso` | 2 | Guía local necesaria | `CaminosSinPeso.java`, `MainCaminosSinPeso.java` |
| `java21/03-algoritmos/grafos/recorridos/orden-visita` | 2 | Guía local necesaria | `MainRecorridos.java`, `Recorridos.java` |
| `java21/03-algoritmos/grafos/topologico` | 2 | Guía local necesaria | `MainTopologico.java`, `OrdenTopologico.java` |
| `java21/03-algoritmos/insercion` | 1 | Secuencia interna breve | `Insercion.java` |
| `java21/03-algoritmos/ordenamientos/burbuja-optimizada` | 2 | Guía local necesaria | `BurbujaOptimizada.java`, `MainBurbuja.java` |
| `java21/03-algoritmos/ordenamientos/insercion-binaria` | 2 | Guía local necesaria | `InsercionBinaria.java`, `MainInsercionBinaria.java` |
| `java21/03-algoritmos/ordenamientos` | 2 | Guía local necesaria | `MainOrdenamientos.java`, `Ordenadores.java` |
| `java21/03-algoritmos/programacion-dinamica/cambio-monedas` | 2 | Guía local necesaria | `MainMonedas.java`, `Monedas.java` |
| `java21/03-algoritmos/programacion-dinamica/mochila-01` | 1 | Secuencia interna breve | `Mochila01.java` |
| `java21/03-algoritmos/recursion` | 1 | Secuencia interna breve | `FibonacciMemoizado.java` |
| `java21/03-algoritmos/voraces` | 1 | Secuencia interna breve | `SeleccionActividades.java` |
| `java21/04-patrones-diseno/abstract-factory/tema-consola` | 6 | Guía local necesaria | `Boton.java`, `Dialogo.java`, `Fabrica.java`, `FabricaClara.java`, `FabricaOscura.java`, `MainAbstractFactory.java` |
| `java21/04-patrones-diseno/adapter` | 4 | Guía local necesaria | `AdaptadorTemperatura.java`, `MainAdapter.java`, `SensorCelsius.java`, `TermometroLegado.java` |
| `java21/04-patrones-diseno/builder/solicitud` | 2 | Guía local necesaria | `MainBuilder.java`, `Solicitud.java` |
| `java21/04-patrones-diseno/chain-of-responsibility/reportes-partida` | 7 | Guía local necesaria | `EventoPartida.java`, `MainCadenaResponsabilidad.java`, `ManejadorEquipamiento.java`, `ManejadorEvento.java`, `ManejadorObjetivo.java`, `ManejadorReconocimiento.java`, `TipoEvento.java` |
| `java21/04-patrones-diseno/command/deshacer` | 4 | Guía local necesaria | `AgregarTexto.java`, `Comando.java`, `Editor.java`, `MainCommand.java` |
| `java21/04-patrones-diseno/composite/arbol-archivos` | 4 | Guía local necesaria | `Archivo.java`, `Carpeta.java`, `Elemento.java`, `MainComposite.java` |
| `java21/04-patrones-diseno/decorator` | 3 | Guía local necesaria | `MainDecorator.java`, `Notificador.java`, `Notificadores.java` |
| `java21/04-patrones-diseno/factory-method` | 5 | Guía local necesaria | `CreadorExportadores.java`, `CreadorTexto.java`, `Exportador.java`, `ExportadorTexto.java`, `MainFactoryMethod.java` |
| `java21/04-patrones-diseno/factory/basico` | 4 | Guía local necesaria | `Correo.java`, `Factory.java`, `MainFactoryBasica.java`, `Mensaje.java` |
| `java21/04-patrones-diseno/observer/basico` | 3 | Guía local necesaria | `Escucha.java`, `MainObservadorBasico.java`, `Observador.java` |
| `java21/04-patrones-diseno/observer` | 4 | Guía local necesaria | `CentroEventos.java`, `Evento.java`, `MainObserver.java`, `Observador.java` |
| `java21/04-patrones-diseno/strategy-tarifas` | 3 | Guía local necesaria | `EstrategiaTarifa.java`, `MainTarifas.java`, `Tarifas.java` |
| `java21/04-patrones-diseno/strategy/basico` | 3 | Guía local necesaria | `Descuento.java`, `MainStrategy.java`, `Strategy.java` |
| `java21/04-patrones-diseno/template-method/reportes` | 4 | Guía local necesaria | `MainTemplateMethod.java`, `ProcesoReporte.java`, `ReporteCsv.java`, `ReporteTexto.java` |
| `java21/05-patrones-diseno-counter-strike/abstract-factory` | 10 | Guía local necesaria | `EtiquetaInventario.java`, `EtiquetaMarcador.java`, `FabricaHud.java`, `FabricaHudClara.java`, `FabricaHudOscura.java`, `InventarioClaro.java`, `InventarioOscuro.java`, `MainAbstractFactoryCS.java`, `MarcadorClaro.java`, `MarcadorOscuro.java` |
| `java21/05-patrones-diseno-counter-strike/adapter` | 4 | Guía local necesaria | `AdaptadorPing.java`, `MainAdapterCS.java`, `TelemetriaLegada.java`, `VistaPing.java` |
| `java21/05-patrones-diseno-counter-strike/builder` | 3 | Guía local necesaria | `ConfiguracionSala.java`, `ConfiguradorSala.java`, `MainBuilderCS.java` |
| `java21/05-patrones-diseno-counter-strike/chain-of-responsibility` | 7 | Guía local necesaria | `AvisoRonda.java`, `MainCadenaCS.java`, `ManejadorAviso.java`, `ManejadorInventario.java`, `ManejadorReconocimiento.java`, `ManejadorRescate.java`, `TipoAviso.java` |
| `java21/05-patrones-diseno-counter-strike/command` | 4 | Guía local necesaria | `ComandoMarcador.java`, `MainCommandCS.java`, `MarcadorPartida.java`, `SumarRondaCt.java` |
| `java21/05-patrones-diseno-counter-strike/composite` | 4 | Guía local necesaria | `ArchivoMapa.java`, `CarpetaMapa.java`, `MainCompositeCS.java`, `RecursoMapa.java` |
| `java21/05-patrones-diseno-counter-strike/decorator` | 6 | Guía local necesaria | `AvisoBase.java`, `AvisoDeRonda.java`, `AvisoEquipo.java`, `AvisoUrgente.java`, `DecoradorAviso.java`, `MainDecoratorCS.java` |
| `java21/05-patrones-diseno-counter-strike/facade` | 1 | Secuencia interna breve | `FachadaCounterStrike.java` |
| `java21/05-patrones-diseno-counter-strike/factory-method` | 7 | Guía local necesaria | `CreadorCsv.java`, `CreadorReporte.java`, `CreadorTexto.java`, `ExportadorCsv.java`, `ExportadorResultado.java`, `ExportadorTexto.java`, `MainFactoryMethodCS.java` |
| `java21/05-patrones-diseno-counter-strike/factory` | 4 | Guía local necesaria | `FabricaMensaje.java`, `MainFactoryCS.java`, `MensajeChat.java`, `MensajeSala.java` |
| `java21/05-patrones-diseno-counter-strike/infraestructura` | 10 | Guía local necesaria | `Bando.java`, `ControladorPartida.java`, `Equipo.java`, `EstadoPartida.java`, `EstadoRehen.java`, `Jugador.java`, `MapaPartida.java`, `ObjetoVirtual.java`, `Rehen.java`, `VistaConsola.java` |
| `java21/05-patrones-diseno-counter-strike` | 1 | Secuencia interna breve | `MainCounterStrike.java` |
| `java21/05-patrones-diseno-counter-strike/observer` | 4 | Guía local necesaria | `MainObserverCS.java`, `MarcadorRonda.java`, `ObservadorPuntuacion.java`, `PantallaEspectador.java` |
| `java21/05-patrones-diseno-counter-strike/strategy-puntuacion` | 5 | Guía local necesaria | `MainPuntuacionCS.java`, `ReglaCasual.java`, `ReglaCompetitiva.java`, `ReglaPuntos.java`, `TablaPuntos.java` |
| `java21/05-patrones-diseno-counter-strike/strategy` | 5 | Guía local necesaria | `GestorEconomia.java`, `MainStrategyCS.java`, `PoliticaCompra.java`, `PoliticaEco.java`, `PoliticaEquipo.java` |
| `java21/05-patrones-diseno-counter-strike/template-method` | 4 | Guía local necesaria | `MainTemplateCS.java`, `ProcesoReporte.java`, `ReporteCsv.java`, `ReporteTexto.java` |
| `javascript/01-fundamentos/closures` | 1 | Secuencia interna breve | `closures.js` |
| `javascript/01-fundamentos/event-loop` | 1 | Secuencia interna breve | `event_loop.js` |
| `javascript/01-fundamentos/funciones` | 1 | Secuencia interna breve | `funciones.js` |
| `javascript/01-fundamentos/generadores-iteradores` | 1 | Secuencia interna breve | `generadores_iteradores.js` |
| `javascript/01-fundamentos/map-set-referencias` | 1 | Secuencia interna breve | `map_set_referencias.js` |
| `javascript/01-fundamentos/promesas-asincronas` | 1 | Secuencia interna breve | `promesas_asincronas.js` |
| `javascript/01-fundamentos/sintaxis` | 1 | Secuencia interna breve | `variables.js` |
| `javascript/02-estructuras-datos/arbol-avl` | 2 | Guía local necesaria | `ArbolAVL.js`, `main.js` |
| `javascript/02-estructuras-datos/cola-circular` | 2 | Guía local necesaria | `cola.js`, `main.js` |
| `javascript/02-estructuras-datos/cola-enlazada` | 2 | Guía local necesaria | `ColaEnlazada.js`, `main.js` |
| `javascript/02-estructuras-datos/deque` | 2 | Guía local necesaria | `DequeCurso.js`, `main.js` |
| `javascript/02-estructuras-datos/grafos/ponderados` | 2 | Guía local necesaria | `GrafoPonderado.js`, `main.js` |
| `javascript/02-estructuras-datos/heap-maximo` | 2 | Guía local necesaria | `HeapMaximo.js`, `main.js` |
| `javascript/02-estructuras-datos/heap-minimo` | 1 | Secuencia interna breve | `heap_minimo.js` |
| `javascript/02-estructuras-datos/linked-list/circular` | 2 | Guía local necesaria | `ListaCircular.js`, `main.js` |
| `javascript/02-estructuras-datos/linked-list/doble-circular` | 2 | Guía local necesaria | `ListaDobleCircular.js`, `main.js` |
| `javascript/02-estructuras-datos/linked-list/doble` | 2 | Guía local necesaria | `ListaDoble.js`, `main.js` |
| `javascript/02-estructuras-datos/linked-list/simple` | 2 | Guía local necesaria | `ListaSimple.js`, `main.js` |
| `javascript/02-estructuras-datos/pila` | 1 | Secuencia interna breve | `Pila.js` |
| `javascript/02-estructuras-datos/tabla-hash/direccionamiento-abierto` | 2 | Guía local necesaria | `HashAbierto.js`, `main.js` |
| `javascript/02-estructuras-datos/trie` | 2 | Guía local necesaria | `main.js`, `Trie.js` |
| `javascript/02-estructuras-datos/union-find` | 2 | Guía local necesaria | `main.js`, `UnionFind.js` |
| `javascript/03-algoritmos/bfs-dfs` | 1 | Secuencia interna breve | `bfs_dfs.js` |
| `javascript/03-algoritmos/busqueda-binaria` | 1 | Secuencia interna breve | `BusquedaBinaria.js` |
| `javascript/03-algoritmos/busqueda-rangos` | 2 | Guía local necesaria | `LimitesOrdenados.js`, `main.js` |
| `javascript/03-algoritmos/cuatro-reinas` | 1 | Secuencia interna breve | `cuatro_reinas.js` |
| `javascript/03-algoritmos/euclides` | 1 | Secuencia interna breve | `Euclides.js` |
| `javascript/03-algoritmos/mochila-01` | 1 | Secuencia interna breve | `mochila_01.js` |
| `javascript/03-algoritmos/ordenamientos/comparativa-cinco` | 2 | Guía local necesaria | `main.js`, `Ordenadores.js` |
| `javascript/03-algoritmos/ordenamientos/insercion-binaria` | 2 | Guía local necesaria | `InsercionBinaria.js`, `main.js` |
| `javascript/04-patrones-diseno/abstract-factory/tema-consola` | 2 | Guía local necesaria | `Familias.js`, `main.js` |
| `javascript/04-patrones-diseno/adapter/unidades` | 2 | Guía local necesaria | `main.js`, `sensores.js` |
| `javascript/04-patrones-diseno/builder/solicitud` | 2 | Guía local necesaria | `main.js`, `Solicitud.js` |
| `javascript/04-patrones-diseno/command/deshacer` | 2 | Guía local necesaria | `Comandos.js`, `main.js` |
| `javascript/04-patrones-diseno/composite/arbol-archivos` | 2 | Guía local necesaria | `Elementos.js`, `main.js` |
| `javascript/04-patrones-diseno/decorator/notificaciones` | 2 | Guía local necesaria | `main.js`, `notificadores.js` |
| `javascript/04-patrones-diseno/factory-method/exportadores` | 2 | Guía local necesaria | `creadores.js`, `main.js` |
| `javascript/04-patrones-diseno/observer/basico` | 2 | Guía local necesaria | `main.js`, `Observer.js` |
| `javascript/04-patrones-diseno/observer` | 2 | Guía local necesaria | `BusEventos.js`, `main.js` |
| `javascript/04-patrones-diseno/strategy/basico` | 1 | Secuencia interna breve | `strategy_funciones.js` |
| `javascript/04-patrones-diseno/strategy/tarifas` | 2 | Guía local necesaria | `main.js`, `tarifas.js` |
| `javascript/04-patrones-diseno/template-method/reportes` | 2 | Guía local necesaria | `main.js`, `Reportes.js` |
| `kotlin/01-fundamentos/excepciones-personalizadas` | 2 | Guía local necesaria | `Inventario.kt`, `MainExcepciones.kt` |
| `kotlin/01-fundamentos/extensiones-y-lambdas` | 1 | Secuencia interna breve | `extensiones_y_lambdas.kt` |
| `kotlin/01-fundamentos/funciones` | 3 | Guía local necesaria | `Callbacks.kt`, `Excepciones.kt`, `Lambdas.kt` |
| `kotlin/01-fundamentos/nulos-y-sealed` | 1 | Secuencia interna breve | `nulos_y_sealed.kt` |
| `kotlin/01-fundamentos/secuencias-perezosas` | 1 | Secuencia interna breve | `secuencias_perezosas.kt` |
| `kotlin/01-fundamentos/sintaxis` | 2 | Guía local necesaria | `Control.kt`, `Tipos.kt` |
| `kotlin/01-fundamentos/tipos` | 2 | Guía local necesaria | `Contrato.kt`, `Persona.kt` |
| `kotlin/01-fundamentos/varianza-genericos` | 1 | Secuencia interna breve | `varianza_genericos.kt` |
| `kotlin/02-estructuras-datos/arbol-avl` | 2 | Guía local necesaria | `ArbolAVL.kt`, `MainArbolAVL.kt` |
| `kotlin/02-estructuras-datos/arbol-bst` | 2 | Guía local necesaria | `ArbolBST.kt`, `MainArbolBST.kt` |
| `kotlin/02-estructuras-datos/cola-circular` | 2 | Guía local necesaria | `ColaCircular.kt`, `MainColaCircular.kt` |
| `kotlin/02-estructuras-datos/cola-enlazada` | 2 | Guía local necesaria | `ColaEnlazada.kt`, `MainColaEnlazada.kt` |
| `kotlin/02-estructuras-datos/deque` | 2 | Guía local necesaria | `DequeCurso.kt`, `MainDeque.kt` |
| `kotlin/02-estructuras-datos/grafos/ponderados` | 2 | Guía local necesaria | `GrafoPonderado.kt`, `MainGrafoPonderado.kt` |
| `kotlin/02-estructuras-datos/grafos/representacion` | 2 | Guía local necesaria | `Grafo.kt`, `MainGrafo.kt` |
| `kotlin/02-estructuras-datos/heap-maximo` | 2 | Guía local necesaria | `HeapMaximo.kt`, `MainHeapMaximo.kt` |
| `kotlin/02-estructuras-datos/heap-prioridades` | 1 | Secuencia interna breve | `heap_prioridades.kt` |
| `kotlin/02-estructuras-datos/linked-list/circular` | 2 | Guía local necesaria | `ListaCircular.kt`, `MainListaCircular.kt` |
| `kotlin/02-estructuras-datos/linked-list/doble-circular` | 2 | Guía local necesaria | `ListaDobleCircular.kt`, `MainListaDobleCircular.kt` |
| `kotlin/02-estructuras-datos/linked-list/doble` | 2 | Guía local necesaria | `ListaDoble.kt`, `MainListaDoble.kt` |
| `kotlin/02-estructuras-datos/linked-list/simple` | 2 | Guía local necesaria | `ListaSimple.kt`, `MainListaSimple.kt` |
| `kotlin/02-estructuras-datos/pila` | 2 | Guía local necesaria | `MainPila.kt`, `Pila.kt` |
| `kotlin/02-estructuras-datos/tabla-hash/direccionamiento-abierto` | 2 | Guía local necesaria | `HashAbierto.kt`, `MainHashAbierto.kt` |
| `kotlin/02-estructuras-datos/tabla-hash` | 2 | Guía local necesaria | `MainTablaHash.kt`, `TablaHash.kt` |
| `kotlin/02-estructuras-datos/trie` | 2 | Guía local necesaria | `MainTrie.kt`, `Trie.kt` |
| `kotlin/02-estructuras-datos/union-find` | 2 | Guía local necesaria | `MainUnionFind.kt`, `UnionFind.kt` |
| `kotlin/03-algoritmos/bfs-grafo` | 1 | Secuencia interna breve | `bfs_grafo.kt` |
| `kotlin/03-algoritmos/busqueda-binaria` | 1 | Secuencia interna breve | `BusquedaBinaria.kt` |
| `kotlin/03-algoritmos/busqueda-rangos` | 2 | Guía local necesaria | `LimitesOrdenados.kt`, `MainLimitesOrdenados.kt` |
| `kotlin/03-algoritmos/cambio-monedas` | 1 | Secuencia interna breve | `cambio_monedas.kt` |
| `kotlin/03-algoritmos/euclides` | 1 | Secuencia interna breve | `Euclides.kt` |
| `kotlin/03-algoritmos/insercion` | 1 | Secuencia interna breve | `Insercion.kt` |
| `kotlin/03-algoritmos/mochila-01` | 1 | Secuencia interna breve | `mochila_01.kt` |
| `kotlin/03-algoritmos/ordenamientos/comparativa-cinco` | 2 | Guía local necesaria | `MainOrdenamientos.kt`, `Ordenadores.kt` |
| `kotlin/03-algoritmos/ordenamientos/insercion-binaria` | 2 | Guía local necesaria | `InsercionBinaria.kt`, `MainInsercionBinaria.kt` |
| `kotlin/04-patrones-diseno/abstract-factory/tema-consola` | 2 | Guía local necesaria | `Familias.kt`, `MainAbstractFactory.kt` |
| `kotlin/04-patrones-diseno/adapter/unidades` | 2 | Guía local necesaria | `adapter_unidades.kt`, `MainAdapter.kt` |
| `kotlin/04-patrones-diseno/builder/solicitud` | 2 | Guía local necesaria | `MainBuilder.kt`, `Solicitud.kt` |
| `kotlin/04-patrones-diseno/command/deshacer` | 2 | Guía local necesaria | `Comandos.kt`, `MainCommand.kt` |
| `kotlin/04-patrones-diseno/composite/arbol-archivos` | 2 | Guía local necesaria | `Elementos.kt`, `MainComposite.kt` |
| `kotlin/04-patrones-diseno/decorator/notificaciones` | 2 | Guía local necesaria | `decorator_notificaciones.kt`, `MainDecorator.kt` |
| `kotlin/04-patrones-diseno/factory-method` | 3 | Guía local necesaria | `Exportador.kt`, `Fabrica.kt`, `MainFactoryMethod.kt` |
| `kotlin/04-patrones-diseno/factory/basico` | 2 | Guía local necesaria | `Factory.kt`, `MainFactory.kt` |
| `kotlin/04-patrones-diseno/observer/basico` | 2 | Guía local necesaria | `MainObservador.kt`, `Observador.kt` |
| `kotlin/04-patrones-diseno/strategy/basico` | 2 | Guía local necesaria | `MainStrategy.kt`, `Strategy.kt` |
| `kotlin/04-patrones-diseno/template-method/reportes` | 2 | Guía local necesaria | `MainTemplateMethod.kt`, `Reportes.kt` |
| `nasm-x64/01-fundamentos/control` | 1 | Secuencia interna breve | `bucles.asm` |
| `nasm-x64/01-fundamentos/memoria-y-salida` | 1 | Secuencia interna breve | `memoria_y_salida.asm` |
| `nasm-x64/01-fundamentos/registros-y-sistema` | 1 | Secuencia interna breve | `registros_y_sistema.asm` |
| `nasm-x64/01-fundamentos/sintaxis` | 1 | Secuencia interna breve | `registros.asm` |
| `nasm-x64/01-fundamentos/sistema` | 1 | Secuencia interna breve | `hola_linux.asm` |
| `nasm-x64/01-fundamentos/subrutinas` | 1 | Secuencia interna breve | `pila.asm` |
| `nasm-x64/02-estructuras-datos/arreglo` | 1 | Secuencia interna breve | `arreglo.asm` |
| `nasm-x64/03-algoritmos/busqueda-binaria` | 1 | Secuencia interna breve | `busqueda_binaria.asm` |
| `nasm-x64/03-algoritmos/busqueda-lineal` | 1 | Secuencia interna breve | `busqueda_lineal.asm` |
| `nasm-x64/03-algoritmos/contador-binario` | 1 | Secuencia interna breve | `contador_binario.asm` |
| `nasm-x64/03-algoritmos/contador` | 1 | Secuencia interna breve | `contador.asm` |
| `nasm-x64/03-algoritmos/euclides` | 1 | Secuencia interna breve | `euclides.asm` |
| `nasm-x64/03-algoritmos/fibonacci` | 1 | Secuencia interna breve | `fibonacci.asm` |
| `powershell/01-fundamentos/funciones-avanzadas` | 1 | Secuencia interna breve | `funciones_avanzadas.ps1` |
| `powershell/01-fundamentos/funciones` | 1 | Secuencia interna breve | `funciones.ps1` |
| `powershell/01-fundamentos/json-y-objetos` | 1 | Secuencia interna breve | `json_y_objetos.ps1` |
| `powershell/01-fundamentos/pipeline-objetos` | 1 | Secuencia interna breve | `pipeline_objetos.ps1` |
| `powershell/01-fundamentos/sintaxis` | 1 | Secuencia interna breve | `variables.ps1` |
| `powershell/02-estructuras-datos/cola-generica` | 1 | Secuencia interna breve | `cola_generica.ps1` |
| `powershell/02-estructuras-datos/pila` | 1 | Secuencia interna breve | `pila.ps1` |
| `powershell/03-algoritmos/busqueda-binaria` | 1 | Secuencia interna breve | `busqueda_binaria.ps1` |
| `powershell/03-algoritmos/euclides` | 1 | Secuencia interna breve | `euclides.ps1` |
| `powershell/03-algoritmos/frecuencias-objetos` | 1 | Secuencia interna breve | `frecuencias_objetos.ps1` |
| `powershell/04-patrones-diseno/callback/funciones` | 1 | Secuencia interna breve | `callback.ps1` |
| `powershell/04-patrones-diseno/observer` | 2 | Guía local necesaria | `Eventos.ps1`, `main.ps1` |
| `python/01-fundamentos/context-managers` | 1 | Secuencia interna breve | `context_managers.py` |
| `python/01-fundamentos/dataclasses-y-propiedades` | 1 | Secuencia interna breve | `dataclasses_y_propiedades.py` |
| `python/01-fundamentos/decoradores` | 1 | Secuencia interna breve | `decoradores.py` |
| `python/01-fundamentos/excepciones-personalizadas` | 2 | Guía local necesaria | `inventario.py`, `main.py` |
| `python/01-fundamentos/funciones-orden-superior` | 1 | Secuencia interna breve | `funciones_orden_superior.py` |
| `python/01-fundamentos/generadores-y-comprensiones` | 1 | Secuencia interna breve | `generadores_y_comprensiones.py` |
| `python/01-fundamentos/objetos` | 1 | Secuencia interna breve | `clases.py` |
| `python/01-fundamentos/protocolos-y-genericos` | 1 | Secuencia interna breve | `protocolos_y_genericos.py` |
| `python/01-fundamentos/sintaxis` | 1 | Secuencia interna breve | `control.py` |
| `python/02-estructuras-datos/arbol-avl` | 2 | Guía local necesaria | `avl.py`, `main.py` |
| `python/02-estructuras-datos/arbol-bst` | 2 | Guía local necesaria | `arbol.py`, `main.py` |
| `python/02-estructuras-datos/cola-circular` | 2 | Guía local necesaria | `cola.py`, `main.py` |
| `python/02-estructuras-datos/cola-enlazada` | 2 | Guía local necesaria | `cola.py`, `main.py` |
| `python/02-estructuras-datos/deque` | 2 | Guía local necesaria | `deque.py`, `main.py` |
| `python/02-estructuras-datos/grafos/ponderados` | 2 | Guía local necesaria | `grafo.py`, `main.py` |
| `python/02-estructuras-datos/grafos/tipos` | 2 | Guía local necesaria | `grafo.py`, `main.py` |
| `python/02-estructuras-datos/heap-maximo` | 2 | Guía local necesaria | `heap.py`, `main.py` |
| `python/02-estructuras-datos/heaps-y-prioridades` | 2 | Guía local necesaria | `cola_prioridad.py`, `main.py` |
| `python/02-estructuras-datos/linked-list/circular` | 2 | Guía local necesaria | `lista.py`, `main.py` |
| `python/02-estructuras-datos/linked-list/doble-circular` | 2 | Guía local necesaria | `lista.py`, `main.py` |
| `python/02-estructuras-datos/linked-list/doble` | 2 | Guía local necesaria | `lista.py`, `main.py` |
| `python/02-estructuras-datos/linked-list/simple` | 2 | Guía local necesaria | `lista.py`, `main.py` |
| `python/02-estructuras-datos/pila` | 2 | Guía local necesaria | `main.py`, `pila.py` |
| `python/02-estructuras-datos/tabla-hash/direccionamiento-abierto` | 2 | Guía local necesaria | `main.py`, `tabla.py` |
| `python/02-estructuras-datos/trie` | 2 | Guía local necesaria | `main.py`, `trie.py` |
| `python/02-estructuras-datos/union-find` | 2 | Guía local necesaria | `main.py`, `union_find.py` |
| `python/03-algoritmos/bfs-dfs` | 1 | Secuencia interna breve | `bfs_dfs.py` |
| `python/03-algoritmos/busqueda-binaria` | 1 | Secuencia interna breve | `busqueda_binaria.py` |
| `python/03-algoritmos/busqueda-rangos` | 2 | Guía local necesaria | `limites.py`, `main.py` |
| `python/03-algoritmos/cuatro-reinas` | 1 | Secuencia interna breve | `cuatro_reinas.py` |
| `python/03-algoritmos/dijkstra` | 1 | Secuencia interna breve | `dijkstra.py` |
| `python/03-algoritmos/euclides` | 1 | Secuencia interna breve | `euclides.py` |
| `python/03-algoritmos/grafos/dijkstra` | 1 | Secuencia interna breve | `dijkstra.py` |
| `python/03-algoritmos/grafos/expansion-minima` | 2 | Guía local necesaria | `main.py`, `mst.py` |
| `python/03-algoritmos/grafos/floyd-warshall` | 1 | Secuencia interna breve | `floyd_warshall.py` |
| `python/03-algoritmos/merge-sort` | 1 | Secuencia interna breve | `merge_sort.py` |
| `python/03-algoritmos/mochila-01` | 1 | Secuencia interna breve | `mochila_01.py` |
| `python/03-algoritmos/ordenamientos/comparativa-cinco` | 2 | Guía local necesaria | `main.py`, `ordenamientos.py` |
| `python/03-algoritmos/ordenamientos/insercion-binaria` | 2 | Guía local necesaria | `insercion_binaria.py`, `main.py` |
| `python/03-algoritmos/programacion-dinamica` | 2 | Guía local necesaria | `main.py`, `monedas.py` |
| `python/03-algoritmos/seleccion-intervalos` | 1 | Secuencia interna breve | `seleccion_intervalos.py` |
| `python/04-patrones-diseno/abstract-factory/tema-consola` | 2 | Guía local necesaria | `familias.py`, `main.py` |
| `python/04-patrones-diseno/adapter` | 2 | Guía local necesaria | `conversor.py`, `main.py` |
| `python/04-patrones-diseno/builder/solicitud` | 2 | Guía local necesaria | `main.py`, `solicitud.py` |
| `python/04-patrones-diseno/chain-of-responsibility/reportes-partida` | 2 | Guía local necesaria | `cadena.py`, `main.py` |
| `python/04-patrones-diseno/command/deshacer` | 2 | Guía local necesaria | `comandos.py`, `main.py` |
| `python/04-patrones-diseno/composite/arbol-archivos` | 2 | Guía local necesaria | `elementos.py`, `main.py` |
| `python/04-patrones-diseno/decorator/notificaciones` | 2 | Guía local necesaria | `decorator_objetos.py`, `main.py` |
| `python/04-patrones-diseno/factory-method` | 3 | Guía local necesaria | `creadores.py`, `main.py`, `productos.py` |
| `python/04-patrones-diseno/observer/basico` | 2 | Guía local necesaria | `main.py`, `observador.py` |
| `python/04-patrones-diseno/strategy` | 2 | Guía local necesaria | `estrategias.py`, `main.py` |
| `python/04-patrones-diseno/template-method/reportes` | 2 | Guía local necesaria | `main.py`, `reporte.py` |
| `python/05-patrones-diseno-counter-strike/abstract_factory` | 2 | Guía local necesaria | `__init__.py`, `familias.py` |
| `python/05-patrones-diseno-counter-strike/adapter` | 2 | Guía local necesaria | `__init__.py`, `ping.py` |
| `python/05-patrones-diseno-counter-strike/builder` | 2 | Guía local necesaria | `__init__.py`, `sala.py` |
| `python/05-patrones-diseno-counter-strike/chain_of_responsibility` | 2 | Guía local necesaria | `__init__.py`, `cadena.py` |
| `python/05-patrones-diseno-counter-strike/command` | 2 | Guía local necesaria | `__init__.py`, `marcador.py` |
| `python/05-patrones-diseno-counter-strike/composite` | 2 | Guía local necesaria | `__init__.py`, `mapas.py` |
| `python/05-patrones-diseno-counter-strike/decorator` | 2 | Guía local necesaria | `__init__.py`, `avisos.py` |
| `python/05-patrones-diseno-counter-strike/facade` | 2 | Guía local necesaria | `__init__.py`, `fachada.py` |
| `python/05-patrones-diseno-counter-strike/factory_method` | 2 | Guía local necesaria | `__init__.py`, `reportes.py` |
| `python/05-patrones-diseno-counter-strike/factory` | 2 | Guía local necesaria | `__init__.py`, `chat.py` |
| `python/05-patrones-diseno-counter-strike/infraestructura` | 4 | Guía local necesaria | `__init__.py`, `controlador.py`, `modelo.py`, `vista.py` |
| `python/05-patrones-diseno-counter-strike` | 1 | Secuencia interna breve | `main.py` |
| `python/05-patrones-diseno-counter-strike/observer` | 2 | Guía local necesaria | `__init__.py`, `eventos.py` |
| `python/05-patrones-diseno-counter-strike/strategy_puntuacion` | 2 | Guía local necesaria | `__init__.py`, `reglas.py` |
| `python/05-patrones-diseno-counter-strike/strategy` | 2 | Guía local necesaria | `__init__.py`, `economia.py` |
| `python/05-patrones-diseno-counter-strike/template_method` | 2 | Guía local necesaria | `__init__.py`, `plantilla.py` |
| `ruby/01-fundamentos/bloques-y-enumerables` | 1 | Secuencia interna breve | `bloques_y_enumerables.rb` |
| `ruby/01-fundamentos/enumeradores-perezosos` | 1 | Secuencia interna breve | `enumeradores_perezosos.rb` |
| `ruby/01-fundamentos/excepciones-personalizadas` | 2 | Guía local necesaria | `inventario.rb`, `main.rb` |
| `ruby/01-fundamentos/modulos-y-mixins` | 1 | Secuencia interna breve | `modulos_y_mixins.rb` |
| `ruby/01-fundamentos/objetos` | 1 | Secuencia interna breve | `contador.rb` |
| `ruby/01-fundamentos/sintaxis` | 1 | Secuencia interna breve | `variables.rb` |
| `ruby/02-estructuras-datos/arbol-avl` | 2 | Guía local necesaria | `avl.rb`, `main.rb` |
| `ruby/02-estructuras-datos/arbol-bst` | 2 | Guía local necesaria | `arbol_bst.rb`, `main.rb` |
| `ruby/02-estructuras-datos/cola-circular` | 2 | Guía local necesaria | `cola.rb`, `main.rb` |
| `ruby/02-estructuras-datos/cola-enlazada` | 2 | Guía local necesaria | `cola.rb`, `main.rb` |
| `ruby/02-estructuras-datos/deque` | 2 | Guía local necesaria | `deque.rb`, `main.rb` |
| `ruby/02-estructuras-datos/grafos/ponderados` | 2 | Guía local necesaria | `grafo.rb`, `main.rb` |
| `ruby/02-estructuras-datos/heap-maximo` | 2 | Guía local necesaria | `heap.rb`, `main.rb` |
| `ruby/02-estructuras-datos/linked-list/circular` | 2 | Guía local necesaria | `lista.rb`, `main.rb` |
| `ruby/02-estructuras-datos/linked-list/doble-circular` | 2 | Guía local necesaria | `lista.rb`, `main.rb` |
| `ruby/02-estructuras-datos/linked-list/doble` | 2 | Guía local necesaria | `lista.rb`, `main.rb` |
| `ruby/02-estructuras-datos/linked-list/simple` | 2 | Guía local necesaria | `lista.rb`, `main.rb` |
| `ruby/02-estructuras-datos/pila` | 2 | Guía local necesaria | `main.rb`, `pila.rb` |
| `ruby/02-estructuras-datos/tabla-hash/direccionamiento-abierto` | 2 | Guía local necesaria | `main.rb`, `tabla.rb` |
| `ruby/02-estructuras-datos/trie` | 2 | Guía local necesaria | `main.rb`, `trie.rb` |
| `ruby/02-estructuras-datos/union-find` | 2 | Guía local necesaria | `main.rb`, `union_find.rb` |
| `ruby/03-algoritmos/bfs-grafo` | 1 | Secuencia interna breve | `bfs_grafo.rb` |
| `ruby/03-algoritmos/busqueda-binaria` | 1 | Secuencia interna breve | `busqueda_binaria.rb` |
| `ruby/03-algoritmos/busqueda-rangos` | 2 | Guía local necesaria | `limites.rb`, `main.rb` |
| `ruby/03-algoritmos/euclides` | 1 | Secuencia interna breve | `euclides.rb` |
| `ruby/03-algoritmos/mochila-01` | 1 | Secuencia interna breve | `mochila_01.rb` |
| `ruby/03-algoritmos/ordenamientos/comparativa-cinco` | 2 | Guía local necesaria | `main.rb`, `ordenamientos.rb` |
| `ruby/03-algoritmos/ordenamientos/insercion-binaria` | 2 | Guía local necesaria | `insercion_binaria.rb`, `main.rb` |
| `ruby/04-patrones-diseno/abstract-factory/tema-consola` | 2 | Guía local necesaria | `familias.rb`, `main.rb` |
| `ruby/04-patrones-diseno/adapter/unidades` | 2 | Guía local necesaria | `main.rb`, `sensores.rb` |
| `ruby/04-patrones-diseno/builder/solicitud` | 2 | Guía local necesaria | `main.rb`, `solicitud.rb` |
| `ruby/04-patrones-diseno/command/deshacer` | 2 | Guía local necesaria | `comandos.rb`, `main.rb` |
| `ruby/04-patrones-diseno/composite/arbol-archivos` | 2 | Guía local necesaria | `elementos.rb`, `main.rb` |
| `ruby/04-patrones-diseno/decorator/notificaciones` | 2 | Guía local necesaria | `main.rb`, `notificadores.rb` |
| `ruby/04-patrones-diseno/factory-method/exportadores` | 2 | Guía local necesaria | `fabrica.rb`, `main.rb` |
| `ruby/04-patrones-diseno/observer/basico` | 2 | Guía local necesaria | `main.rb`, `observador.rb` |
| `ruby/04-patrones-diseno/observer` | 2 | Guía local necesaria | `centro_eventos.rb`, `main.rb` |
| `ruby/04-patrones-diseno/strategy/tarifas` | 2 | Guía local necesaria | `estrategias.rb`, `main.rb` |
| `ruby/04-patrones-diseno/template-method/reportes` | 2 | Guía local necesaria | `main.rb`, `reporte.rb` |
| `shell/01-fundamentos/argumentos-getopts` | 1 | Secuencia interna breve | `argumentos_getopts.sh` |
| `shell/01-fundamentos/composicion/tuberias` | 2 | Guía local necesaria | `funciones.sh`, `main.sh` |
| `shell/01-fundamentos/control` | 1 | Secuencia interna breve | `condiciones.sh` |
| `shell/01-fundamentos/flujos` | 1 | Secuencia interna breve | `tuberias.sh` |
| `shell/01-fundamentos/funciones-y-trap` | 1 | Secuencia interna breve | `funciones_y_trap.sh` |
| `shell/01-fundamentos/funciones` | 1 | Secuencia interna breve | `parametros.sh` |
| `shell/01-fundamentos/sintaxis` | 1 | Secuencia interna breve | `variables.sh` |
| `shell/01-fundamentos/variables-y-quoting` | 1 | Secuencia interna breve | `variables_y_quoting.sh` |
| `shell/03-algoritmos/euclides` | 1 | Secuencia interna breve | `euclides.sh` |
| `shell/03-algoritmos/frecuencia-de-palabras` | 1 | Secuencia interna breve | `frecuencia_de_palabras.sh` |
| `shell/03-algoritmos/primos` | 1 | Secuencia interna breve | `primos.sh` |
| `shell/03-algoritmos/seleccion-registros` | 1 | Secuencia interna breve | `seleccion_registros.sh` |
| `typescript/01-fundamentos/discriminated-unions` | 1 | Secuencia interna breve | `discriminated_unions.ts` |
| `typescript/01-fundamentos/funciones` | 3 | Guía local necesaria | `async.ts`, `callbacks.ts`, `genericos.ts` |
| `typescript/01-fundamentos/genericos-y-comparadores` | 1 | Secuencia interna breve | `genericos_y_comparadores.ts` |
| `typescript/01-fundamentos/promesas-async` | 1 | Secuencia interna breve | `promesas_async.ts` |
| `typescript/01-fundamentos/readonly-e-inmutabilidad` | 1 | Secuencia interna breve | `readonly_e_inmutabilidad.ts` |
| `typescript/01-fundamentos/sintaxis` | 2 | Guía local necesaria | `control.ts`, `variables.ts` |
| `typescript/01-fundamentos/tipos-condicionales` | 1 | Secuencia interna breve | `tipos_condicionales.ts` |
| `typescript/01-fundamentos/tipos` | 2 | Guía local necesaria | `interfaces.ts`, `narrowing.ts` |
| `typescript/01-fundamentos/uniones-y-narrowing` | 1 | Secuencia interna breve | `uniones_y_narrowing.ts` |
| `typescript/02-estructuras-datos/arbol-avl` | 2 | Guía local necesaria | `ArbolAVL.ts`, `MainArbolAVL.ts` |
| `typescript/02-estructuras-datos/arbol-bst` | 2 | Guía local necesaria | `Arbol.ts`, `MainArbolBST.ts` |
| `typescript/02-estructuras-datos/cola-circular` | 3 | Guía local necesaria | `cola_circular.ts`, `ColaCircular.ts`, `MainColaCircular.ts` |
| `typescript/02-estructuras-datos/cola-enlazada` | 2 | Guía local necesaria | `ColaEnlazada.ts`, `MainColaEnlazada.ts` |
| `typescript/02-estructuras-datos/deque` | 2 | Guía local necesaria | `DequeEnlazado.ts`, `MainDeque.ts` |
| `typescript/02-estructuras-datos/grafos/ponderados` | 2 | Guía local necesaria | `GrafoPonderado.ts`, `MainGrafoPonderado.ts` |
| `typescript/02-estructuras-datos/grafos/tipos` | 2 | Guía local necesaria | `Grafo.ts`, `MainTiposGrafo.ts` |
| `typescript/02-estructuras-datos/heap-maximo` | 2 | Guía local necesaria | `HeapMaximo.ts`, `MainHeapMaximo.ts` |
| `typescript/02-estructuras-datos/heap` | 2 | Guía local necesaria | `MainHeap.ts`, `MinHeap.ts` |
| `typescript/02-estructuras-datos/linked-list/circular` | 2 | Guía local necesaria | `ListaCircular.ts`, `MainListaCircular.ts` |
| `typescript/02-estructuras-datos/linked-list/doble-circular` | 2 | Guía local necesaria | `ListaDobleCircular.ts`, `MainListaDobleCircular.ts` |
| `typescript/02-estructuras-datos/linked-list/doble` | 2 | Guía local necesaria | `ListaDoble.ts`, `MainListaDoble.ts` |
| `typescript/02-estructuras-datos/linked-list/simple` | 2 | Guía local necesaria | `lista_simple.ts`, `MainListaSimple.ts` |
| `typescript/02-estructuras-datos/pila` | 2 | Guía local necesaria | `MainPila.ts`, `pila.ts` |
| `typescript/02-estructuras-datos/tabla-hash/direccionamiento-abierto` | 2 | Guía local necesaria | `HashAbierto.ts`, `MainHashAbierto.ts` |
| `typescript/02-estructuras-datos/trie` | 2 | Guía local necesaria | `MainTrie.ts`, `Trie.ts` |
| `typescript/02-estructuras-datos/union-find` | 2 | Guía local necesaria | `MainUnionFind.ts`, `UnionFind.ts` |
| `typescript/03-algoritmos/bfs-dfs` | 1 | Secuencia interna breve | `bfs_dfs.ts` |
| `typescript/03-algoritmos/busqueda-binaria` | 1 | Secuencia interna breve | `busqueda_binaria.ts` |
| `typescript/03-algoritmos/busqueda-rangos` | 2 | Guía local necesaria | `LimitesOrdenados.ts`, `MainLimitesOrdenados.ts` |
| `typescript/03-algoritmos/cuatro-reinas` | 1 | Secuencia interna breve | `cuatro_reinas.ts` |
| `typescript/03-algoritmos/dijkstra` | 1 | Secuencia interna breve | `dijkstra.ts` |
| `typescript/03-algoritmos/euclides` | 1 | Secuencia interna breve | `euclides.ts` |
| `typescript/03-algoritmos/grafos/dijkstra` | 1 | Secuencia interna breve | `cuadratico.ts` |
| `typescript/03-algoritmos/grafos/expansion-minima` | 1 | Secuencia interna breve | `kruskal.ts` |
| `typescript/03-algoritmos/grafos/topologico` | 1 | Secuencia interna breve | `kahn.ts` |
| `typescript/03-algoritmos/insercion` | 1 | Secuencia interna breve | `insercion.ts` |
| `typescript/03-algoritmos/merge-sort` | 1 | Secuencia interna breve | `merge_sort.ts` |
| `typescript/03-algoritmos/mochila-01` | 1 | Secuencia interna breve | `mochila_01.ts` |
| `typescript/03-algoritmos/ordenamientos/comparativa-cinco` | 2 | Guía local necesaria | `MainOrdenamientos.ts`, `Ordenadores.ts` |
| `typescript/03-algoritmos/ordenamientos/insercion-binaria` | 2 | Guía local necesaria | `InsercionBinaria.ts`, `MainInsercionBinaria.ts` |
| `typescript/03-algoritmos/programacion-dinamica` | 2 | Guía local necesaria | `MainMonedas.ts`, `Monedas.ts` |
| `typescript/04-patrones-diseno/abstract-factory/tema-consola` | 2 | Guía local necesaria | `Familias.ts`, `MainAbstractFactory.ts` |
| `typescript/04-patrones-diseno/adapter/unidades` | 2 | Guía local necesaria | `adapter_unidades.ts`, `MainAdapter.ts` |
| `typescript/04-patrones-diseno/builder/solicitud` | 2 | Guía local necesaria | `MainBuilder.ts`, `Solicitud.ts` |
| `typescript/04-patrones-diseno/command/deshacer` | 2 | Guía local necesaria | `Comandos.ts`, `MainCommand.ts` |
| `typescript/04-patrones-diseno/composite/arbol-archivos` | 2 | Guía local necesaria | `Elementos.ts`, `MainComposite.ts` |
| `typescript/04-patrones-diseno/decorator/notificaciones` | 2 | Guía local necesaria | `decorator_notificaciones.ts`, `MainDecorator.ts` |
| `typescript/04-patrones-diseno/factory-method/documentos` | 2 | Guía local necesaria | `FactoryMethod.ts`, `MainFactoryMethod.ts` |
| `typescript/04-patrones-diseno/factory/basico` | 2 | Guía local necesaria | `factory.ts`, `MainFactory.ts` |
| `typescript/04-patrones-diseno/observer/basico` | 2 | Guía local necesaria | `MainObserverBasico.ts`, `observador.ts` |
| `typescript/04-patrones-diseno/observer` | 3 | Guía local necesaria | `BusEventos.ts`, `Evento.ts`, `MainObserver.ts` |
| `typescript/04-patrones-diseno/strategy/basico` | 2 | Guía local necesaria | `MainStrategy.ts`, `strategy.ts` |
| `typescript/04-patrones-diseno/template-method/reportes` | 2 | Guía local necesaria | `MainTemplateMethod.ts`, `Reportes.ts` |
| `typescript/05-patrones-diseno-counter-strike/abstract-factory` | 2 | Guía local necesaria | `FamiliasHud.ts`, `MainFamiliasHud.ts` |
| `typescript/05-patrones-diseno-counter-strike/adapter` | 2 | Guía local necesaria | `MainPing.ts`, `Ping.ts` |
| `typescript/05-patrones-diseno-counter-strike/builder` | 2 | Guía local necesaria | `MainSala.ts`, `Sala.ts` |
| `typescript/05-patrones-diseno-counter-strike/chain-of-responsibility` | 2 | Guía local necesaria | `Cadena.ts`, `MainCadena.ts` |
| `typescript/05-patrones-diseno-counter-strike/command` | 2 | Guía local necesaria | `Comandos.ts`, `MainComandos.ts` |
| `typescript/05-patrones-diseno-counter-strike/composite` | 2 | Guía local necesaria | `MainRecursos.ts`, `Recursos.ts` |
| `typescript/05-patrones-diseno-counter-strike/decorator` | 2 | Guía local necesaria | `Avisos.ts`, `MainAvisos.ts` |
| `typescript/05-patrones-diseno-counter-strike/facade` | 1 | Secuencia interna breve | `FachadaCounterStrike.ts` |
| `typescript/05-patrones-diseno-counter-strike/factory-method` | 2 | Guía local necesaria | `Exportadores.ts`, `MainExportadores.ts` |
| `typescript/05-patrones-diseno-counter-strike/factory` | 2 | Guía local necesaria | `Chat.ts`, `MainChat.ts` |
| `typescript/05-patrones-diseno-counter-strike/infraestructura` | 5 | Guía local necesaria | `ControladorPartida.ts`, `Jugador.ts`, `Partida.ts`, `Rehen.ts`, `VistaConsola.ts` |
| `typescript/05-patrones-diseno-counter-strike` | 1 | Secuencia interna breve | `MainCounterStrike.ts` |
| `typescript/05-patrones-diseno-counter-strike/observer` | 2 | Guía local necesaria | `MainMarcadorObservable.ts`, `MarcadorObservable.ts` |
| `typescript/05-patrones-diseno-counter-strike/strategy-puntuacion` | 2 | Guía local necesaria | `MainReglas.ts`, `Reglas.ts` |
| `typescript/05-patrones-diseno-counter-strike/strategy` | 2 | Guía local necesaria | `Economia.ts`, `MainEconomia.ts` |
| `typescript/05-patrones-diseno-counter-strike/template-method` | 2 | Guía local necesaria | `MainReportes.ts`, `Reportes.ts` |
