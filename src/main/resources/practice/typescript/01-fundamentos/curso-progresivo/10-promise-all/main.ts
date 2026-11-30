// Promise.all conserva el orden de entrada y rechaza el conjunto si una promesa falla.
// Compilar: tsc --strict --target ES2022 --module commonjs main.ts
// Ejecutar: node main.js

async function main(): Promise<void> {
    const resultados = await Promise.all([Promise.resolve(4), Promise.resolve(7)]);
    console.log(resultados.join(", "));
    try {
        await Promise.all([Promise.resolve(1), Promise.reject(new Error("Sin stock"))]);
    } catch (error: unknown) {
        if (error instanceof Error) console.log(error.message);
    }
}
void main();

// Salida esperada:
// 4, 7
// Sin stock
