# Tipos utilitarios y condicionales — TypeScript 5.9

## Concepto

Pick, Partial y Respuesta<T> describen transformaciones de tipos. actualizar combina propiedades con spread. Pick no elimina propiedades del objeto en ejecución.

## Bottom-up

1. `tipos_condicionales.ts`: definir Producto.
2. Declarar Publico, Parcial y Respuesta<T>.
3. Implementar actualizar y crear las variables de ejemplo.

## Top-down

1. Bosquejar la actualización parcial y la respuesta numérica en `tipos_condicionales.ts`.
2. Deducir los tipos y la firma de actualizar.
3. Completar las declaraciones y la implementación.

Son pasos internos de escritura o estudio; no se crean clases ni archivos adicionales. Los bocetos pueden estar incompletos hasta definir los tipos y funciones necesarios.

## Híbrido y comprobación

Trabaja en una copia de esta carpeta con TypeScript 5.9 y Node.js 24. Compila con:

```powershell
tsc --strict --target ES2022 --module commonjs --moduleDetection force --outDir dist tipos_condicionales.ts
```

Ejecuta los JavaScript emitidos en dist con Node según la salida descrita. Si el archivo no tiene llamada propia, basta comprobar tipos o añadir un cliente temporal en una copia.

Resultado esperado:

```text
El producto actualizado tiene disponible=false; publico sigue apuntando al producto original con disponible=true; respuesta contiene valor=42.
```

## Reto

Añadir Respuesta<string> y explicar por qué el objeto publico conserva disponible.
