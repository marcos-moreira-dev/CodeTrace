// CodeTrace | Referencia: C# 12 / .NET 8
// Compilar: dotnet build (desde un proyecto de consola con ambos archivos .cs)
// Ejecutar: dotnet run
// Desde la carpeta del ejercicio, en una copia.

using System;
using System.Collections.Generic;
namespace CodeTrace.Practica.Patrones.Command;

/// <summary>
/// Cliente Command: desacoplar invocador de receptor, conservar
/// comandos ejecutados y aplicar deshacer LIFO. Stack&lt;IComando&gt;
/// es una colección estándar de .NET. La interfaz no es solamente
/// un callback, pues almacena estado reversible.
/// </summary>
public static class MainCommand
{
    // Demuestra la separación entre el invocador, el comando reversible y el receptor.
    public static void Main()
    {
        var e=new Editor();
        // La pila conserva comandos ejecutados, no copias del editor.
        var historia=new Stack<IComando>();
        foreach(string parte in new[]{"Hola"," mundo"})
        {
            IComando c=new AgregarTexto(e,parte);
            c.Ejecutar();historia.Push(c);
        }
        if(e.Texto!="Hola mundo")throw new Exception("Ejecución");
        // Deshace la última edición en orden inverso al de ejecución.
        historia.Pop().Deshacer();
        if(e.Texto!="Hola")throw new Exception("Deshacer");
        Console.WriteLine(e.Texto);
    }
}

/*
 * Salida esperada de consola:
 *   Hola
 * El historial Stack<IComando> deshace la última inserción.
 */
