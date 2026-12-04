# Composite — guía de construcción

**Objetivo:** Calcular el tamaño de archivos y carpetas usando el mismo contrato.

Elemento declara bytes. Archivo devuelve su tamaño; Carpeta suma recursivamente el tamaño de sus hijos. El ejemplo supone un árbol sin ciclos indirectos.

## Bottom-up — recomendado para una primera reconstrucción

1. `Elemento.java`
2. `Archivo.java`
3. `Carpeta.java`
4. `MainComposite.java`

## Top-down — bosquejar antes de implementar

1. `MainComposite.java`
2. `Elemento.java`
3. `Archivo.java`
4. `Carpeta.java`

El cliente inicial es un boceto: puede no compilar hasta completar sus colaboradores. Vuelve al cliente para verificar el comportamiento.

## Híbrido

Crea primero un archivo; agrega una carpeta con archivos; anida otra carpeta y prueba la suma.

## Verificación

Compila la unidad completa con el comando de sus cabeceras, en una copia. Ejecuta su cliente; conserva las salidas y las comprobaciones existentes.

**Reto:** Calcula a mano los 220 bytes del cliente antes de ejecutarlo.
