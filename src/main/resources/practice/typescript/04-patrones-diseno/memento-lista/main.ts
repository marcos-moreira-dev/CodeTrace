// tsc --strict --target ES2022 --module commonjs main.ts
// node main.js

// El cuidador conserva la instantánea sin conocer los detalles internos.
import { Lista } from "./lista";
const lista = new Lista();
lista.agregar("Pan");
const copia = lista.guardar();
lista.agregar("Leche");
console.log(lista.mostrar());
lista.restaurar(copia);
console.log(lista.mostrar());
lista.agregar("Arroz");
lista.restaurar(copia);
console.log(lista.mostrar());

// Salida esperada:
// Pan, Leche
// Pan
// Pan
