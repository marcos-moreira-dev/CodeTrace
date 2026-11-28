# Auditoría curricular V11

## Incorporaciones originales
13 proyectos multiarchivo: 11 patrones y dos arquitecturas. Se mantiene el alcance de V10 y las rutas anteriores.

- TypeScript: Memento (lista de compras, restauraciones repetidas), Visitor (multas), Mediator (sala), Flyweight (árboles), arquitectura de eventos síncronos (taller con terminación idempotente).
- C++23: State (pedido, estado terminal), Proxy (inventario y autorización), Memento (notas, instantánea encapsulada).
- Python: Prototype (copia independiente de ingredientes), Mediator (turnos), monolito modular (restaurante; caja y cocina con APIs distintas y rechazo de cobro duplicado).
- C#14: Prototype (recetas), Mediator (turnos).

Se añadieron ejemplos seleccionados de patrones ya existentes en otros lenguajes, no se reclama cobertura completa de GoF. Los ejemplos arquitectónicos son demostraciones de consola sin persistencia de producción, red ni garantías transaccionales distribuidas. Los comentarios explican el concepto local y los comandos sencillos aparecen en el cliente.

## Evidencia nueva
11/13 nuevas unidades ejecutadas con salida exacta, sin stderr; 2 C# no ejecutadas porque no está disponible dotnet. C++ con GCC 14.2, C++23, -Wall -Wextra -Wpedantic -Werror. TypeScript 5.8.3, Node 22.16.0, --strict. Python con CPython del entorno. No se ha ejecutado el nuevo verificador en Windows ni se ha repetido la auditoría de sanitizadores V10.

Además se intentó la repetición acumulativa de 498 unidades. El entorno interrumpió la ejecución por límite de tiempo; se conservaron 345 resultados visibles: 127 OK y 218 HERRAMIENTA_AUSENTE (dotnet). Este registro parcial no sustituye la auditoría completa. La prueba independiente de las 13 unidades sí concluyó y está registrada en RESULTADOS-NUEVOS-V11.json.

## Inventario y alcance
498 unidades: 471 individuales y 27 proyectos multiarchivo. Por lenguaje: 227 C#, 188 Python, 30 C, 31 C++, 22 TypeScript. 489 conservan evidencia favorable acumulada (no se trata de una compilación completa nueva); nueve C# pendientes de pruebas reales. Se comprobaron todas las huellas de los archivos registrados. Las fuentes V10 se conservaron sin cambios.

El nuevo verificar.py usa el manifiesto, copia las fuentes a carpetas temporales, comprueba SHA-256, ejecuta compiladores con argumentos separados, captura UTF-8 y compara la salida normalizando únicamente finales de línea. Puede filtrar por lenguaje y manifiesto. Se probó en Linux en las unidades nuevas excepto C#. La rama C# del verificador y la rama Java están preparadas pero no verificadas; el paquete no contiene Java y no se presume que este script sea aún el verificador global de Windows. El script registra errores de herramientas, tiempo de espera, ejecución y salida; no realiza pruebas de memoria.

## Pendientes
Consolidación con los recursos del repositorio (incluida la amplia biblioteca Java), resolución de colisiones semánticas, auditoría de comentarios antiguos, catálogo, pruebas específicas de bibliotecas estáticas/dinámicas, verificador final Windows, CI y distribución. No se ha modificado GitHub en esta ronda. Las 75 pruebas C/C++ anteriores del repositorio no se añaden a los recuentos del paquete independiente.
