// Una tupla define el tipo de cada posición.
// Compilar: tsc --strict --target ES2022 --module commonjs main.ts
// Ejecutar: node main.js

const punto: [string, number, number] = ["A", 4, 7];
const [nombre, x, y] = punto;
console.log(`${nombre}: ${x + y}`);

// Salida esperada:
// A: 11
