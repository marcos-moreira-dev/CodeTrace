# Auditoría curricular V8 — .NET 10 / C# 14

## Evidencia recibida
Informe Windows de 28-11-2026, SDK 10.0.300, commit 66d6ac161edc6677024d0c8110634bfe0ed75900.
206/206 compilados y ejecutados con código de salida cero, 202 salidas exactas, 4 con U+FFFD al capturar caracteres no ASCII. No se registraron errores de compilación o ejecución. Se preservan los programas originales; la corrección prevista es fijar UTF-8 al producir la salida en el arnés de pruebas, no cambiar la expectativa ni eliminar tildes. Revalidación pendiente.

## Cambios
- Migración de los 206 proyectos existentes y 12 nuevos a net10.0, LangVersion 14.0; 218 proyectos.
- 178 ejercicios Python sin cambios, resultados heredados de V7.
- Los nuevos ejemplos son originales, inspirados en documentación oficial; no ejercicios atribuidos al libro Nakov. Los ejercicios tradicionales se conservan.

| Ejercicio | Versión de introducción | Concepto |
|---|---|---|
| 04-colecciones-expresiones | C# 12 | Una expresión de colección usa el tipo de destino; .. incorpora los elementos de otra colección. |
| 05-constructor-primario | C# 12 | Los parámetros del constructor primario están disponibles en el cuerpo de la clase; no son propiedades automáticamente. |
| 06-record-with | C# 9 | with crea una copia de un record y cambia solo los miembros indicados. |
| 07-patron-lista | C# 11 | Un patrón de lista compara posiciones; .. permite cualquier cantidad de elementos intermedios. |
| 08-params-span | C# 13 | params ReadOnlySpan<T> admite varios argumentos sin exigir un arreglo explícito al llamador. |
| 09-lock | C# 13 / .NET 9+ | System.Threading.Lock protege la sección crítica; el incremento compartido no debe ejecutarse simultáneamente. |
| 10-field | C# 14 | field accede al campo de respaldo generado por el compilador y permite validar el valor en set. |
| 11-extension-metodo | C# 14 | Un bloque extension declara miembros para un tipo receptor sin modificar su definición. |
| 12-extension-propiedad | C# 14 | Una propiedad de extensión permite consultar un valor calculado como miembro del receptor. |
| 13-asignacion-condicional-nula | C# 14 | ?. permite asignar solo cuando el receptor existe; si es null no evalúa el lado derecho. |
| 14-nameof-generico | C# 14 | nameof puede recibir un tipo genérico abierto; devuelve el nombre sin los argumentos de tipo. |
| 15-lambda-parametro-modificado | C# 14 | Una lambda con parámetro ref puede omitir el tipo explícito cuando el delegado proporciona ese tipo. |

Fuentes oficiales de Microsoft Learn:
- https://learn.microsoft.com/en-us/dotnet/csharp/whats-new/csharp-14/
- https://learn.microsoft.com/en-us/dotnet/csharp/whats-new/csharp-13/
- https://learn.microsoft.com/en-us/dotnet/csharp/whats-new/csharp-12/
- https://learn.microsoft.com/en-us/dotnet/csharp/whats-new/csharp-version-history

Los doce programas nuevos requieren compilación real. El SDK sigue ausente en el entorno de generación. No se afirma que hayan pasado las pruebas. No se han incorporado patrones de diseño ni arquitecturas.
