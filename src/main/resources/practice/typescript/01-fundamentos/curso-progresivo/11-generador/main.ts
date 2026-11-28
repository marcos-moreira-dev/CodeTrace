// yield suspende el generador hasta que se solicita el siguiente valor.
// Compilar: tsc --strict --target ES2022 --module commonjs main.ts
// Ejecutar: node main.js

function* pares(limite: number): Generator<number> {
    for (let i = 2; i <= limite; i += 2) yield i;
}
console.log([...pares(7)].join(", "));
console.log([...pares(1)].length);

// Salida esperada:
// 2, 4, 6
// 0
