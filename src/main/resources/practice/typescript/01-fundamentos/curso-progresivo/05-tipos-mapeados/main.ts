// Un tipo mapeado transforma las propiedades de otro tipo.
// Compilar: tsc --strict --target ES2022 --module commonjs main.ts
// Ejecutar: node main.js

type Indicadores<T> = { [K in keyof T]: boolean };
type Producto = { nombre: string; precio: number };
const validado: Indicadores<Producto> = { nombre: true, precio: false };
console.log(validado.nombre && validado.precio);

// Salida esperada:
// false
