// unknown obliga a validar el tipo en ejecución antes de utilizar una entrada externa.
// Compilar: tsc --strict --target ES2022 --module commonjs main.ts
// Ejecutar: node main.js

function cantidad(dato: unknown): number | null {
    if (typeof dato !== "number" || !Number.isInteger(dato) || dato < 0) return null;
    return dato;
}
console.log(cantidad(JSON.parse("12")));
console.log(cantidad(JSON.parse('"12"')));

// Salida esperada:
// 12
// null
