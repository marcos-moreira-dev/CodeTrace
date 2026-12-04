-- CodeTrace | PostgreSQL 18 | referencia: ejecutar en base desechable.
CREATE TABLE product(id integer PRIMARY KEY, name text NOT NULL UNIQUE, price numeric(10,2) NOT NULL CHECK(price>=0));
CREATE TABLE branch(id integer PRIMARY KEY, name text NOT NULL UNIQUE);
CREATE TABLE stock(product_id integer REFERENCES product, branch_id integer REFERENCES branch, quantity integer NOT NULL CHECK(quantity>=0), PRIMARY KEY(product_id,branch_id));
