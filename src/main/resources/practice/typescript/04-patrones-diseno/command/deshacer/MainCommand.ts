// CodeTrace | Referencia: TypeScript 5.9 / ES2022 / Node.js 24
// Compilar: tsc --strict --target ES2022 --module commonjs MainCommand.ts
// Ejecutar: node MainCommand.js
// Desde la carpeta del ejercicio, en una copia.

import { AgregarTexto, Editor, type Comando } from "./Comandos";
/**
 * Cliente Command con historial LIFO; cada comando conoce ejecutar
 * y deshacer, mientras el editor conoce el estado real.
 *
 * A diferencia de un callback sin estado, un comando puede almacenar
 * lo necesario para restaurar el estado previo.
 */
// El invocador conserva una pila de comandos en lugar de depender del mecanismo de edición.
const editor=new Editor(),historial:Comando[]=[];
// Cada petición se convierte en un objeto con estado propio antes de entrar en el historial.
for(const parte of ["Hola"," mundo"]){
    const c=new AgregarTexto(editor,parte);
    c.ejecutar();historial.push(c);
}
if(editor.texto!=="Hola mundo")throw Error("Ejecutar");
// Revierte la acción más reciente respetando el orden LIFO.
historial.pop()!.deshacer();
if(String(editor.texto)!=="Hola")throw Error("Deshacer");
console.log(editor.texto);

/*
 * Salida esperada de consola:
 *   Hola
 * La pila de comandos restablece el texto anterior sin cambiar el receptor.
 */
