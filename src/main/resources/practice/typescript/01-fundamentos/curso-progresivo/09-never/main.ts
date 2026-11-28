// never permite comprobar exhaustividad en una unión discriminada.
// Compilar: tsc --strict --target ES2022 --module commonjs main.ts
// Ejecutar: node main.js

type Figura = { tipo: "cuadrado"; lado: number } | { tipo: "rectangulo"; base: number; altura: number };
function area(f: Figura): number {
    switch (f.tipo) {
        case "cuadrado": return f.lado ** 2;
        case "rectangulo": return f.base * f.altura;
        default: { const imposible: never = f; return imposible; }
    }
}
console.log(area({ tipo: "rectangulo", base: 3, altura: 4 }));

// Salida esperada:
// 12
