# CodeTrace 0.4.0 — candidata de desarrollo

**Estado:** 0.4.0-SNAPSHOT; no es una versión oficial ni un tag publicado.

## Alcance

- 1.037 fuentes existentes, 14 lenguajes; se conserva el material original salvo correcciones concretas.
- Java 21 y TypeScript: 369 fuentes prioritarias, 155 guías y 31 diagramas particulares.
- JavaFX 21: 8 aplicaciones, 8 PNG de ejecución en Windows conservados byte por byte.
- PostgreSQL 18: 10 unidades con base ficticia, comprobaciones y reversión de cambios.
- Spring Boot 4: 6 proyectos independientes, pruebas HTTP, sin persistencia ni servicios externos.
- Caché v18, preservando v15, v16 y v17; selector con 17 entradas independientes (14 lenguajes y tres tecnologías); documentación en solo lectura y contador de fuentes separado de guías.
- 24 proyectos/unidades con acceso directo a las fuentes de estudio, POM autónomos para JavaFX y Spring Boot y explicaciones del propósito de BUILD_ORDER.md. Los dominios y el código originales se conservan.
- Comentarios técnicos en español junto a conceptos de SQL, JavaFX y Spring Boot, con consultas SQL formateadas por cláusulas.
- Política SVG permite flechas internas sin habilitar referencias externas; extracción rechaza symlinks en los paquetes.
- QA combinada local y workflow de laboratorios con pruebas independientes.

## Criterios para declarar estable

1. Verify y empaquetado Windows aprobados para el commit candidato exacto.
2. Workflow de laboratorios aprobado: TypeScript 5.9.3/Node 24, seis proyectos Spring, diez unidades PostgreSQL, JavaFX, recursos offline y compilación/pruebas de los proyectos tal como se extraen en sus carpetas simplificadas.
3. Revisar visualmente CodeTrace: abrir guías, diagramas, catálogo, SQL, imágenes y sesiones anteriores; no confundir guías con práctica.
4. Verificar instalador, portable y SHA-256. Revisar licencia, Javadoc y documentación.
5. Solo después cambiar 0.4.0-SNAPSHOT a 0.4.0, preparar release y merge revisado. El workflow de publicación requiere ejecución manual sobre main, versión estable y confirmación explícita. No elimina ramas.

Las pruebas anteriores no acreditan cambios posteriores. La evidencia de los PNG corresponde a la ejecución original del commit 4bcb2e0; los arquetipos no han cambiado su interfaz desde esa prueba.

La caché anterior se conserva si ya existe. Una sesión trasladada a otro equipo sigue necesitando acceso a su proyecto de referencia. El instalador se verifica estructuralmente, pero la instalación y uso interactivo deben comprobarse en Windows real.

[Protocolo de aceptación final](ACEPTACION-v0.4.0.md).
