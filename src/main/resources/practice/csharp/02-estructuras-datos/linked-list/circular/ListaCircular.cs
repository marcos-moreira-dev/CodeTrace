// CodeTrace | Referencia: C# 12 / .NET 8
// Compilar: dotnet build (desde un proyecto de consola con ambos archivos .cs)
// Ejecutar: dotnet run
// Comandos desde la carpeta del ejercicio, en una copia.

using System;
using System.Collections.Generic;
namespace CodeTrace.Practica.LinkedList.Circular;

/// <summary>Lista circular con último cuyo siguiente enlaza al primero.</summary>
public sealed class ListaCircular<T>
{
    // El nodo de un anillo unitario se apunta a sí mismo.
    private sealed class Nodo
    {
        public T Valor;
        public Nodo Siguiente;
        public Nodo(T valor){Valor=valor;Siguiente=this;}
    }
    private Nodo? _ultimo;
    private int _cantidad;
    // Añade al final en O(1), preservando el enlace del último a la cabeza.
    public void Agregar(T valor)
    {
        var n=new Nodo(valor);
        if(_ultimo is not null)
        {
            n.Siguiente=_ultimo.Siguiente;
            _ultimo.Siguiente=n;
        }
        _ultimo=n;_cantidad++;
    }
    // Desplaza el inicio lógico sin copiar ni mover los nodos.
    public void Rotar(){if(_ultimo is not null)_ultimo=_ultimo.Siguiente;}
    // Devuelve una vista materializada de una vuelta completa; el contador evita un bucle infinito.
    public IReadOnlyList<T> Valores()
    {
        var r=new List<T>();
        if(_ultimo is null)return r;
        Nodo actual=_ultimo.Siguiente;
        for(int i=0;i<_cantidad;i++,actual=actual.Siguiente)r.Add(actual.Valor);
        return r;
    }
}

// Salida esperada:
//   Luis, Mia, Ana
