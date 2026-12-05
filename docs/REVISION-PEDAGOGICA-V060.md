# Retroalimentación de 0.6.0

- Dominio antes de implementación: 16 guías Angular y 8 JavaFX con definición, conceptos, reglas, alcance y captura real. No confundir una analogía de videojuegos con el editor de dibujo.
- Facturador: RESULTADOS.md en la raíz y vista previa en GUIA.md. Los 20 PNG ya existentes se reutilizan sin duplicación.
- JavaFX: captura de ventana nativa optativa, con JavaFX Robot y gestor de ventanas real. El flujo Linux/Openbox conserva evidencias separadas hasta inspección; el script Windows permite repetir la captura en una sesión gráfica. Los PNG originales Windows siguen intactos mientras no se aprueben las nuevas imágenes.
- DrawingApp: el estado inicial vuelve a Ready después de dibujar; Label de estado admite el ancho inferior del BorderPane.
- CSS: 46 de 46 hojas reformateadas (35 Angular, 9 facturador, JavaFX clásico y CSS propio de CodeTrace). Cuatro espacios por nivel, una declaración por línea, separación entre reglas y punto y coma final. Se comparó la secuencia original y reformateada de selectores, declaraciones, comentarios y anidamiento; se conservaron los valores y el orden. Las pruebas de ejecución son independientes y están pendientes.

- Caché v21 separada para no invalidar sesiones de práctica anteriores v20. Pruebas nuevas verifican que las 24 guías sean de consulta y rendericen imágenes locales, y que RESULTADOS.md renderice los 20 PNG del facturador.
- La primera captura nativa con AWT agotó el tiempo. Se sustituyó por JavaFX Robot para evitar mezclar subsistemas gráficos. Se requiere nueva ejecución y revisión visual antes de reemplazar los PNG originales.

- Seis esquemas conceptuales añadidos donde aportan información distinta de la captura: coordenadas, jerarquía, muestreo, agenda, compatibilidad y transiciones. SVG propios, datos ilustrativos y no fotografías; se comprueba su renderizado mediante DomainStudyTest.

- Ejecución 47471195390 produjo ocho ventanas con decoración nativa, pero solo 202 × 225 px; descartadas tras inspección. La captura espera a que el gestor de ventanas se estabilice, fija una geometría de evidencia de 920 × 580 y exige dimensiones mínimas. Se extiende la barra de estado en los ocho arquetipos por consistencia. Pendiente repetir e inspeccionar.
