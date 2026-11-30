// Pick selecciona propiedades; Omit excluye propiedades del contrato estático.
// Compilar: tsc --strict --target ES2022 --module commonjs main.ts
// Ejecutar: node main.js

type Cliente = { id: number; nombre: string; telefono: string };
type Resumen = Pick<Cliente, "id" | "nombre">;
type Nuevo = Omit<Cliente, "id">;
const nuevo: Nuevo = { nombre: "Ana", telefono: "123" };
const resumen: Resumen = { id: 1, nombre: nuevo.nombre };
console.log(resumen.id, resumen.nombre);

// Salida esperada:
// 1 Ana
