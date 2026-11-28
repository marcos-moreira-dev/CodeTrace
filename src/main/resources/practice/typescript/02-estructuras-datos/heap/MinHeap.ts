// CodeTrace | Referencia: TypeScript 5.9 / ES2022 / Node.js 24
// Compilar: tsc --strict --target ES2022 --module commonjs MainHeap.ts
// Ejecutar: node MainHeap.js
// Desde la carpeta del ejercicio, en una copia.

/**
 * Heap mínimo de enteros sobre arreglo, con operaciones O(log n).
 *
 * Un padre no es mayor que sus hijos. No se ordena todo el arreglo
 * después de cada inserción: se restaura solo el camino necesario.
 */
export class MinHeap {
    private datos: number[] = [];

    // Añade al final y asciende mientras el hijo sea menor que su padre: O(log n).
    insertar(valor: number): void {
        const a = this.datos;
        a.push(valor);
        for (let i = a.length - 1; i > 0;) {
            const padre = Math.floor((i - 1) / 2);
            if (a[padre] <= a[i]) break;
            [a[padre], a[i]] = [a[i], a[padre]];
            i = padre;
        }
    }

    // Devuelve el mínimo y restaura el heap descendiendo por el hijo menor: O(log n).
    extraer(): number {
        const a = this.datos;
        if (!a.length) throw Error("Heap vacío");
        const primero = a[0];
        const ultimo = a.pop()!;
        if (a.length) {
            // La raíz se sustituye por el último elemento para conservar la forma del árbol.
            a[0] = ultimo;
            for (let i = 0; ;) {
                let menor = i;
                const izq = 2 * i + 1, der = izq + 1;
                if (izq < a.length && a[izq] < a[menor]) menor = izq;
                if (der < a.length && a[der] < a[menor]) menor = der;
                if (i === menor) break;
                [a[i], a[menor]] = [a[menor], a[i]];
                i = menor;
            }
        }
        return primero;
    }

    // Consulta si hay elementos sin modificar el heap.
    get vacio(): boolean { return this.datos.length === 0; }
}

// Salida esperada:
//   1
//   2
//   5
//   7
//   9
