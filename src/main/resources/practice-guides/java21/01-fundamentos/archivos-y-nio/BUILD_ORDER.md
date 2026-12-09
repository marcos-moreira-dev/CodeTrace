# Archivos y NIO.2 — Java 21

## Concepto

Path identifica una ubicación; Files realiza operaciones. El temporal se crea fuera de la práctica y finally intenta eliminarlo incluso si falla la lectura.

## Bottom-up

1. `ArchivosYNio.java`: importar Path, Files y UTF-8.
2. Crear el temporal; escribir y leer dentro de try.
3. Imprimir texto y nombre; eliminar con finally.

## Top-down

1. Bosquejar la salida y el ciclo de vida del archivo.
2. En `ArchivosYNio.java`, definir creación, escritura, lectura y limpieza.

Los bocetos pueden no compilar hasta completar sus colaboradores. No se crean archivos adicionales para separar tipos internos.

## Híbrido y comprobación

Reconstruye primero un caso mínimo, completa la unidad y comprueba el ejemplo. En PowerShell, desde una copia de esta carpeta, con JDK 21:

```powershell
javac --release 21 -encoding UTF-8 -d out ArchivosYNio.java
java -cp out ArchivosYNio
```

Si falla javac, no ejecutes los clientes.

Resultado esperado:

```text
Hola desde NIO.2
Nombre: codetrace-estudio-… .txt (nombre variable)
```

## Reto

Comprobar que el temporal no permanece; no utilizar archivos personales.

Esta guía se consulta, no se mecanografía.
