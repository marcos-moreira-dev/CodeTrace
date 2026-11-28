// where filtra las filas y select proyecta los datos que devuelve la consulta.
// Compilar: dotnet build
// Ejecutar: dotnet run

var libros = new[] { new { Titulo = "Sol", Paginas = 90 },
                    new { Titulo = "Mar", Paginas = 160 },
                    new { Titulo = "Rio", Paginas = 200 } };
var consulta = from libro in libros
               where libro.Paginas >= 100 && libro.Paginas <= 180
               select libro.Titulo;
Console.WriteLine(string.Join(", ", consulta));

// Salida esperada:
// Mar
