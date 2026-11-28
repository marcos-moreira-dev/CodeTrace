// Una cola utiliza el orden FIFO: el primer elemento añadido sale primero.
// Compilar: dotnet build
// Ejecutar: dotnet run

var cola = new Queue<string>();
cola.Enqueue("Ana");
cola.Enqueue("Luis");
Console.WriteLine(cola.Dequeue());

// Salida esperada:
// Ana
