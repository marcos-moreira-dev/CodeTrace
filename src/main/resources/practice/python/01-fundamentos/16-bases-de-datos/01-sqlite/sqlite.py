# SQLite permite guardar y consultar tablas sin instalar un servidor de bases de datos.
# Ejecutar: python sqlite.py

import sqlite3

conexion = sqlite3.connect(":memory:")
conexion.execute("CREATE TABLE productos (nombre TEXT)")
conexion.execute("INSERT INTO productos VALUES (?)", ("Pan",))
for fila in conexion.execute("SELECT nombre FROM productos"):
    print(fila[0])
conexion.close()

# Salida esperada:
# Pan
