# CodeTrace 0.4.0 — candidata de desarrollo

**Estado:** 0.4.0-SNAPSHOT; no es una versión oficial ni un tag publicado.

## Alcance

- 1.037 fuentes existentes, 14 lenguajes; se conserva el material original salvo correcciones concretas.
- Java 21 y TypeScript: 369 fuentes prioritarias, 155 guías y 31 diagramas particulares.
- JavaFX 21: 8 aplicaciones, 8 PNG de ejecución en Windows conservados byte por byte.
- PostgreSQL 18: 10 unidades con base ficticia, comprobaciones y reversión de cambios.
- Spring Boot 4: 6 proyectos independientes, pruebas HTTP, sin persistencia ni servicios externos.
- Caché v16; documentación en solo lectura; contador de fuentes separado de guías.
- Política SVG permite flechas internas sin habilitar referencias externas; extracción rechaza symlinks en los paquetes.
- QA combinada local y workflow de laboratorios con pruebas independientes.

## Criterios para declarar estable

1. Verify y empaquetado Windows aprobados para el commit candidato exacto.
2. Workflow de laboratorios aprobado: TypeScript 5.9.3/Node 24, seis proyectos Spring, diez unidades PostgreSQL, JavaFX y recursos offline.
3. Revisar visualmente CodeTrace: abrir guías, diagramas, catálogo, SQL, imágenes y sesiones anteriores; no confundir guías con práctica.
4. Verificar instalador, portable y SHA-256. Revisar licencia, Javadoc y documentación.
5. Solo después cambiar 0.4.0-SNAPSHOT a 0.4.0, preparar release y merge revisado. El workflow de publicación requiere ejecución manual sobre main, versión estable y confirmación explícita. No elimina ramas.

Las pruebas anteriores no acreditan cambios posteriores. La evidencia de los PNG corresponde a la ejecución original del commit 4bcb2e0; los arquetipos no han cambiado su interfaz desde esa prueba.

La caché anterior se conserva si ya existe. Una sesión trasladada a otro equipo sigue necesitando acceso a su proyecto de referencia. El instalador se verifica estructuralmente, pero la instalación y uso interactivo deben comprobarse en Windows real.

[Protocolo de aceptación final](ACEPTACION-v0.4.0.md).
