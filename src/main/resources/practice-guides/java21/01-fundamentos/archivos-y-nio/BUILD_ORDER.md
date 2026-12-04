# Archivos y NIO.2

Path identifica una ubicación y Files realiza operaciones. Se crea un temporal fuera del proyecto y finally lo elimina.

Archivos de esta unidad: `ArchivosYNio.java`.

## Bottom-up
Crear Path → try con escritura y lectura UTF-8 → finally con deleteIfExists.

## Top-down
Bosqueja el texto que quieres leer y decide dónde almacenar la copia temporal; después completa el ciclo de vida.

## Híbrido y comprobación
Ejecuta y confirma que el nombre es variable y que el temporal no permanece. No uses archivos personales como datos de prueba.

Trabaja en una copia. Usa las instrucciones de compilación de las cabeceras de las fuentes. Cuando no haya main, crea un cliente temporal fuera de la biblioteca. Los ejemplos independientes no requieren inventar dependencias ni separar los tipos internos en archivos adicionales.
