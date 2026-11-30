# Los segmentos con paso dos separan posiciones pares e impares; un diccionario
# permite comprobar su pertenencia.
# Ejecutar: python letras_alternas.py

def entrelazada(palabra, vocabulario):
    return palabra[::2] in vocabulario and palabra[1::2] in vocabulario

vocabulario = {"sol": True, "mar": True}
print(entrelazada("smoalr", vocabulario))
print(entrelazada("solear", vocabulario))

# Salida esperada:
# True
# False
