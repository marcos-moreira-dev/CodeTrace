# TestCase reúne pruebas; assertEqual compara el resultado real con el esperado.
# Ejecutar: python prueba_unittest.py

import unittest

def doble(n):
    return n * 2

class Pruebas(unittest.TestCase):
    def test_doble(self):
        self.assertEqual(doble(3), 6)

resultado = unittest.TestResult()
unittest.defaultTestLoader.loadTestsFromTestCase(Pruebas).run(resultado)
print(resultado.wasSuccessful())

# Salida esperada:
# True
