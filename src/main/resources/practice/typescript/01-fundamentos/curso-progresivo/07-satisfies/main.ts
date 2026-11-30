// satisfies comprueba compatibilidad sin reemplazar el tipo inferido.
// Compilar: tsc --strict --target ES2022 --module commonjs main.ts
// Ejecutar: node main.js

type Color = "rojo" | "verde";
const valores = { rojo: "#f00", verde: [0, 255, 0] } satisfies Record<Color, string | number[]>;
console.log(valores.rojo.toUpperCase());
console.log(valores.verde[1]);

// Salida esperada:
// #F00
// 255
