# CodeTrace 0.6.0 — Facturador electrónico Ecuador

Categoría única, independiente de JavaFX, Java, PostgreSQL, Spring Boot y Angular. El proyecto de estudio reúne estas últimas tecnologías en una solución de simulación, con guías de reconstrucción. La extracción v20 no modifica v19. El motor de CodeTrace no ejecuta el facturador.

Fuente administrativa y laboratorio tributario aprobados: 34f8350f9a319b71cdacb960cff7fecb402e7d51. CI: 47450615310 y 47450615301. El paquete no declara certificación fiscal. Los archivos originales del SRI y la dependencia W3C se adquieren explícitamente; no se redistribuyen automáticamente. Pendiente incorporar evidencias verificadas y candidato Windows. No publicar release hasta revisión.

## Evidencia y candidato
El flujo facturador-candidate.yml toma los artefactos de las ejecuciones aprobadas 47450615310 (UI/lockfile), 47450615301 (laboratorio XML/SOAP) y 47399745798 (Angular). El colector importa únicamente 31 archivos enumerados, verifica dimensiones de 20 PNG, resultados XML y dependencias del lockfile, y registra SHA-256. El paquete Windows comprueba el JAR real y los hashes de ambos proyectos. No se publica release. La evidencia queda en el artefacto de colección offline; su incorporación definitiva al repositorio está pendiente de revisión.

## Conservación de referencias
Flujo preserve-study-evidence: descarga artefactos aprobados concretos, verifica 31 y 48 hashes, contrasta dependencias directas de los 17 lockfiles con sus package.json, fusiona catálogos sin sobrescribir el código fuente y permite escribir únicamente en la rama de desarrollo si sigue en el SHA esperado. No modifica main ni crea releases. Se conserva el XML generado de laboratorio, no los esquemas oficiales de terceros ni certificados privados. Esta conservación no implica que el candidato Windows haya aprobado.

## Evidencias versionadas
Commit 853766fce5fcf0a81e662c63aabc9cd355fd7074: conservación confirmada por CI 47452247920. 183 entradas del facturador, 384 Angular, 68 PNG, 17 lockfiles. Desde esta versión el candidato se compila a partir de los recursos versionados, no de artefactos temporales. verify-study-evidence.py verifica catálogos, SHA-256 y locks sin red. El paquete no incluye esquemas oficiales de terceros ni claves privadas.
