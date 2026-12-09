# Mercado Delta — dominio compartido

## ¿Qué problema representa?

Una organización necesita conocer su catálogo de productos y las existencias en sus sucursales. El catálogo identifica los artículos y sus precios; el inventario registra las unidades asociadas a cada ubicación. No son el mismo concepto: un producto puede existir en el catálogo sin tener registros de stock.

## Modelo computacional

- product: identificador, nombre único y precio no negativo.
- branch: identificador y nombre de sucursal.
- stock: par de identificadores de producto y sucursal, con cantidad no negativa.

La clave primaria compuesta de stock impide dos filas para la misma pareja. Sus claves foráneas requieren un producto y una sucursal existentes. Cada producto o sucursal puede tener cero o muchas filas de stock; cada fila de stock pertenece exactamente a un producto y a una sucursal.

## Datos iniciales de referencia

| Producto | Precio | North | South |
|---|---:|---:|---:|
| Keyboard | 25.00 | 5 | 3 |
| Mouse | 10.00 | 8 | 0 |
| Monitor | 120.00 | Sin fila | Sin fila |

El total inicial es 16 unidades: North 13 y South 3. La fila de Mouse en South existe con cantidad cero; Monitor no tiene filas de stock. LEFT JOIN puede conservar este último producto con columnas de stock NULL. COALESCE permite mostrar cero en una agregación, pero no convierte la ausencia en una fila almacenada.

## Operaciones y alcance

Las consultas permiten filtrar el catálogo, relacionar productos y sucursales y calcular existencias. Las restricciones protegen la integridad. Las transacciones ilustran cómo reservar o revertir cambios como una transferencia entre sucursales: dos escrituras deben confirmarse juntas para conservar el total.

Este laboratorio es SQL autónomo. No hay usuarios, ventas, compras, auditoría empresarial ni un servicio backend. Las unidades 02 a 10 utilizan la base desechable inicializada en 01-modelo, y las modificaciones de ejemplo se revierten.

## Cómo estudiarlo

Consulta 01-modelo/docs/BUILD_ORDER.md en el árbol de CodeTrace para preparar el esquema y los datos. Después selecciona una unidad de la guía general. No ejecutes las prácticas sobre una base real.
