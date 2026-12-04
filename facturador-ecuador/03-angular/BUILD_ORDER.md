# Reconstrucción Angular — primer corte vertical

Este es el orden recomendado para escribir archivos, no su orden de ejecución.

1. modelos.ts: contrato con la API y validación superficial de entrada.
2. facturacion.service.ts: HttpClient y operaciones REST.
3. app.ts: FormArray, control de estados y respuestas.
4. app.html: controles, filas dinámicas y resumen.
5. styles.css y app.css: shell, grid y adaptación.
6. main.ts e index.html: arranque standalone.
7. package.json, angular.json, tsconfig.json, proxy.conf.json: configuración reproducible.
8. _pruebas: modelo de entrada y navegador contra backend real.

Arrancar PostgreSQL con los cinco SQL, backend en 8080 y npm install seguido de npm start en esta carpeta. El proxy reenvía /api a localhost:8080. No se requieren servicios externos. El ejercicio no es un facturador fiscal: solo borradores en simulación, sin autenticación todavía.

Reto: añade un selector de borradores existentes sin duplicar el motor de cálculo.
