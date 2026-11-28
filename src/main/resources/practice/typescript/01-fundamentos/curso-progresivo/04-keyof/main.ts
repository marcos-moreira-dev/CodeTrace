// keyof restringe las claves y T[K] conserva el tipo de la propiedad.
// Compilar: tsc --strict --target ES2022 --module commonjs main.ts
// Ejecutar: node main.js

function leer<T, K extends keyof T>(objeto: T, clave: K): T[K] {
    return objeto[clave];
}
const libro = { titulo: "Luna", paginas: 120 };
console.log(leer(libro, "titulo"));
console.log(leer(libro, "paginas") + 1);

// Salida esperada:
// Luna
// 121
