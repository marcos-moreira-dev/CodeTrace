# El cociente y el residuo separan una duración en unidades.
# Ejecutar: python descomponer_duracion.py

segundos = 93784
dias = segundos // 86400
resto = segundos % 86400
horas = resto // 3600
minutos = resto % 3600 // 60
print(dias, horas, minutos, resto % 60)

# Salida esperada:
# 1 2 3 4
