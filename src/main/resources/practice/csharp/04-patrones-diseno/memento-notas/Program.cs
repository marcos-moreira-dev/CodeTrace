// Un record inmutable conserva la instantánea de un estado anterior.
// Compilar: dotnet build
// Ejecutar: dotnet run

var nota = new Nota { Texto = "Comprar pan" };
var anterior = nota.Guardar();
nota.Texto = "Comprar leche";
nota.Restaurar(anterior);
Console.WriteLine(nota.Texto);
record Instantanea(string Texto);
class Nota {
    public string Texto { get; set; } = "";
    public Instantanea Guardar() => new(Texto);
    public void Restaurar(Instantanea estado) => Texto = estado.Texto;
}

// Salida esperada:
// Comprar pan
