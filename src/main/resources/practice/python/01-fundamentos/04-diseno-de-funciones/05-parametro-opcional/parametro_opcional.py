# Un valor predeterminado se usa cuando el argumento se omite.
# Ejecutar: python parametro_opcional.py

def aviso(texto, prefijo="INFO"):
    print(prefijo, texto)

aviso("Listo")
aviso("Sin agua", "ALERTA")

# Salida esperada:
# INFO Listo
# ALERTA Sin agua
