# Lenguajes y comandos

CodeTrace no ejecuta automáticamente los archivos de referencia. Estos comandos orientan la práctica en una copia de cada unidad; las dependencias y el archivo de entrada se indican en el ejercicio.

| Lenguaje | Objetivo curricular | Ejemplo |
|---|---|---|
| Java | Java 21 | `javac Main.java`, `java Main` |
| Kotlin | JVM 21 | `kotlinc main.kt -include-runtime -d ejemplo.jar` |
| TypeScript | ES2022, TypeScript según la unidad | `tsc --strict --target ES2022 --module commonjs main.ts`, `node main.js` |
| JavaScript | ES2022 | `node main.js` |
| Python | Python 3 | `python main.py` |
| C | C17/C23 | `gcc -std=c23 main.c -o main` |
| C++ | C++20/C++23 | `g++ -std=c++23 main.cpp -o main` |
| C# | .NET 10/C# 14; ejemplos previos compatibles con .NET 8 | `dotnet build`, `dotnet run` |
| Go | Go 1.24 | `go run main.go` |
| Ruby | Ruby 3.3 | `ruby main.rb` |
| PowerShell | PowerShell 7.4 | `pwsh -File main.ps1` |
| Shell | POSIX sh | `sh main.sh` |
| CMD | Windows CMD | `cmd /c main.cmd` |
| NASM | x86-64 ELF64, Linux/WSL | `nasm -f elf64 main.asm -o main.o`, `ld main.o -o main` |

Los comandos de proyectos multiarchivo deben incluir todas las fuentes necesarias. Una cabecera, clase auxiliar o fragmento de tipos no tiene por qué ejecutar individualmente. Algunos ejemplos Java y TypeScript muestran errores deliberados. Compilar no equivale a ejecutar ni a verificar una salida.
