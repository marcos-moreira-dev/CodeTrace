CREATE TABLE product (
    id integer PRIMARY KEY,              -- Identifica cada fila de forma única y no admite NULL.
    name text NOT NULL UNIQUE,           -- NOT NULL exige un valor; UNIQUE evita duplicados.
    price numeric(10,2) NOT NULL         -- NUMERIC conserva decimales exactos: 10 dígitos, 2 decimales.
        CHECK (price >= 0)               -- CHECK rechaza filas que incumplen la condición.
);

CREATE TABLE branch (
    id integer PRIMARY KEY,
    name text NOT NULL UNIQUE
);

CREATE TABLE stock (
    product_id integer REFERENCES product, -- REFERENCES crea una clave foránea a la clave primaria.
    branch_id integer REFERENCES branch,
    quantity integer NOT NULL CHECK (quantity >= 0),
    PRIMARY KEY (product_id, branch_id)    -- Clave compuesta: la combinación debe ser única.
);
