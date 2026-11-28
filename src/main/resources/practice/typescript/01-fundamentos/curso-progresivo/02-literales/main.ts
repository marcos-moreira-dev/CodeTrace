// Una unión de literales restringe los valores permitidos.
// Compilar: tsc --strict --target ES2022 --module commonjs main.ts
// Ejecutar: node main.js

type Turno = "mañana" | "tarde";
function apertura(turno: Turno): number {
    return turno === "mañana" ? 8 : 14;
}
console.log(apertura("tarde"));

// Salida esperada:
// 14
