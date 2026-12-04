# Diseño del facturador

Paleta azul acero, barra persistente de ambiente, navegación lateral de 230 px y panel de contenido hasta 1200 px. Los datos del comprador, líneas y resumen se separan visualmente. En móvil las líneas se reorganizan en dos columnas, el resumen se apila y no hay scroll horizontal global.

El diseño se concentra en una única pantalla funcional en esta tanda. No hay navegación simulada hacia pantallas inexistentes. El total aparece únicamente al recibir respuesta del backend; se invalida al editar. Los importes de entrada y salida viajan como cadenas decimales; la presentación no convierte a Number. Los identificadores son números y la interfaz limita las entradas monetarias a ocho dígitos enteros por simplicidad.

Las capturas Playwright son página completa y se validará su altura. No se fabrican maquetas como evidencia.
