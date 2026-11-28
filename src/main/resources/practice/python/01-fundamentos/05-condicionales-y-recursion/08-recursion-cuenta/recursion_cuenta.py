# La recursión necesita un caso base y una llamada que se acerque a él.
# Ejecutar: python recursion_cuenta.py

def cuenta(n):
    if n == 0:
        print("Fin")
    else:
        print(n)
        cuenta(n - 1)

cuenta(3)

# Salida esperada:
# 3
# 2
# 1
# Fin
