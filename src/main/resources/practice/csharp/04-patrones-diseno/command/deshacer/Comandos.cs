// CodeTrace | Referencia: C# 12 / .NET 8
// Compilar: dotnet build (desde un proyecto de consola con ambos archivos .cs)
// Ejecutar: dotnet run
// Desde la carpeta del ejercicio, en una copia.

using System;
namespace CodeTrace.Practica.Patrones.Command;

/// <summary>Contrato de una operación reversible (Command).</summary>
public interface IComando{void Ejecutar();void Deshacer();}

/// <summary>Receptor: representa el texto que cambia.</summary>
public sealed class Editor
{
    public string Texto{get;private set;}="";
    // El receptor realiza la edición sin gestionar el historial.
    public void Agregar(string parte)=>Texto+=parte;
    // Recupera el estado que el comando guardó antes de ejecutar la petición.
    public void Restaurar(string estado)=>Texto=estado;
}

/// <summary>Comando concreto que conserva su estado anterior para undo.</summary>
public sealed class AgregarTexto:IComando
{
    private readonly Editor _editor;
    private readonly string _parte;
    private string? _anterior;
    // Vincula el comando concreto con el receptor y el fragmento de texto.
    public AgregarTexto(Editor editor,string parte){_editor=editor;_parte=parte;}
    // Captura la nota anterior antes de delegar la modificación en el editor.
    public void Ejecutar()
    {
        if(_anterior is not null)throw new InvalidOperationException("Ya ejecutado");
        _anterior=_editor.Texto;_editor.Agregar(_parte);
    }
    // Restaura la instantánea y permite una ejecución posterior del mismo comando.
    public void Deshacer()
    {
        if(_anterior is null)throw new InvalidOperationException("No ejecutado");
        _editor.Restaurar(_anterior);_anterior=null;
    }
}

// Salida esperada:
//   Hola
