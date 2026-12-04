BEGIN; -- Inicia una transacción.

INSERT INTO product (id, name, price) -- Inserta una fila indicando las columnas.
VALUES (4, 'Cable', 4.50)
RETURNING id, name, price; -- Devuelve columnas de las filas insertadas.

SELECT name, price
FROM product
WHERE id = 4; -- Filtra las filas antes de devolverlas.

UPDATE product
SET price = 5.00 -- Asigna un nuevo valor.
WHERE id = 4
RETURNING id, price;

DO $$
BEGIN
    IF (SELECT price FROM product WHERE id = 4)
        IS DISTINCT FROM 5.00::numeric THEN
        RAISE EXCEPTION 'Update failed';
    END IF;
END $$;

DELETE FROM product -- Elimina filas, no la tabla.
WHERE id = 4
RETURNING id; -- Devuelve datos de las filas eliminadas.

DO $$
BEGIN
    IF EXISTS (SELECT 1 FROM product WHERE id = 4) THEN -- EXISTS es verdadero si hay alguna fila.
        RAISE EXCEPTION 'Delete failed';
    END IF;
END $$;

ROLLBACK; -- Deshace las modificaciones.
