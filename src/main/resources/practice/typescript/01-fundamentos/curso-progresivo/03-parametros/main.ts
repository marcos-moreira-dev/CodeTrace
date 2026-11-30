// El parámetro opcional admite undefined; ?? conserva el cero.
// Compilar: tsc --strict --target ES2022 --module commonjs main.ts
// Ejecutar: node main.js

function subtotal(cantidad: number, precio = 3, descuento?: number): number {
    return cantidad * precio - (descuento ?? 0);
}
console.log(subtotal(4));
console.log(subtotal(4, 5, 0));

// Salida esperada:
// 12
// 20
