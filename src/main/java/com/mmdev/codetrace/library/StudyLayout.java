package com.mmdev.codetrace.library;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;

/** A shallow study projection of the original, independently tested lab sources. */
final class StudyLayout {
    record Resource(String destination, String source) {}

    private StudyLayout() {}

    static List<Resource> read(String id) throws IOException {
        String manifest = "/learning-labs/study-view/" + id + "/layout.tsv";
        var input = StudyLayout.class.getResourceAsStream(manifest);
        if (input == null) throw new IOException("Missing study layout: " + id);
        var result = new ArrayList<Resource>();
        var seen = new HashSet<String>();
        try (var reader = new BufferedReader(new InputStreamReader(input, StandardCharsets.UTF_8))) {
            String line;
            while ((line = reader.readLine()) != null) {
                if (line.isBlank()) continue;
                String[] columns = line.split("\t", -1);
                if (columns.length != 2 || !safe(columns[0]) || !safe(columns[1])
                        || !seen.add(columns[0]))
                    throw new IOException("Invalid study layout: " + line);
                result.add(new Resource(columns[0], columns[1]));
            }
        }
        if (result.isEmpty() || !result.getFirst().destination().equals("GUIA.md"))
            throw new IOException("Missing study introduction: " + id);
        return List.copyOf(result);
    }

    private static boolean safe(String path) {
        return !path.isBlank() && !path.startsWith("/") && !path.contains("..")
                && !path.contains("\\") && !path.contains(":");
    }

    /** Explain the purpose of every construction-order document, not just the file list. */
    static String explain(String text) {
        String introduction = """

                ## Para qué sirve esta guía

                Esta guía propone un **orden de construcción** para reconstruir el programa desde cero. No es el orden de ejecución de Java, TypeScript o SQL, ni un requisito del compilador. Es una estrategia de aprendizaje.

                - **Bottom-up (de abajo hacia arriba):** empieza por los tipos, funciones o componentes pequeños que otros necesitan; continúa con los que dependen de ellos. Es una buena primera opción si aún no conoces el diseño.
                - **Top-down (de arriba hacia abajo):** empieza por bosquejar el cliente, la interfaz o el resultado que quieres obtener; descubre después sus colaboradores y completa las implementaciones. Los bocetos iniciales pueden no compilar.
                - **Híbrido:** construye una versión mínima que funcione y añade responsabilidades poco a poco, verificando cada avance.

                Elige un recorrido, no los tres a la vez. En CodeTrace abre los archivos de referencia siguiendo la secuencia elegida y reconstruye el código en el espacio virtual o en un proyecto de prueba. Si quieres ejecutarlo, prepara una copia independiente con los archivos de configuración necesarios. No modifiques las referencias de la biblioteca. La guía se consulta, no se mecanografía.

                """;
        int heading = text.indexOf('\n');
        if (heading < 0) return text + introduction;
        return text.substring(0, heading + 1) + introduction + text.substring(heading + 1);
    }

    /** Only documentation is adapted to the new layout; source code remains identical. */
    static String guide(String id, String text) {
        if (id.equals("javafx21")) {
            text = text.replace("El CSS y el pom.xml son compartidos.",
                            "El CSS y el pom.xml pertenecen a este proyecto. Las rutas de reconstrucción se indican desde su raíz.")
                    .replace("PreviewCapture.java es una utilidad",
                            "_soporte/PreviewCapture.java es una utilidad")
                    .replace("## Ejecutar (desde javaFX21)", "## Ejecutar (desde la raíz del proyecto, junto a pom.xml)")
                    .replaceAll("mvn \"-Dmain\\.class=[^\"]+\" javafx:run", "mvn javafx:run")
                    .replaceAll("\\.\\./\\.\\./\\.\\./\\.\\./\\.\\./\\.\\./diagramas/[^)]+\\.svg", "diagrama.svg")
                    .replaceAll("\\.\\./\\.\\./\\.\\./\\.\\./\\.\\./screenshots/[^)]+\\.png", "resultado.png")
                    .replace(" [Galería completa](../../../../../screenshots/README.md).", "")
                    .replace("cuando se haya generado", "incluida aquí")
                    .replace("classic.css", "resources/classic.css")
                    .replace("_soporte/PreviewCapture.java", "src/_soporte/PreviewCapture.java")
                    .replaceAll("`([A-Za-z][A-Za-z0-9]*\\.java)`", "`src/$1`");
        } else if (id.equals("postgresql18")) {
            boolean model = text.contains("](units/");
            text = text.replace("../diagramas/postgresql-relaciones.svg", "relaciones.svg")
                    .replace("../diagramas/postgresql-transaccion.svg", "transaccion.svg")
                    .replace("../../01_schema.sql", "../01-modelo/src/01_schema.sql")
                    .replace("../../02_seed.sql", "../01-modelo/src/02_seed.sql");
            if (model) {
                text = text.replace("](units/", "](../../")
                        .replaceAll("]\\((0[1-4]_[a-z]+\\.sql)\\)", "](../src/$1)")
                        .replaceAll("`(0[1-4]_[a-z]+\\.sql)`", "`src/$1`")
                        .replace("En una terminal de la carpeta que contiene 01_schema.sql",
                                "En una terminal de la carpeta src/ del proyecto, que contiene 01_schema.sql");
            }
        } else if (id.equals("spring-boot4")) {
            text = text.replace("../diagramas/spring-peticion.svg", "flujo.svg")
                    .replace("](projects/", "](../")
                    .replace("Los nombres de abajo corresponden a la vista de estudio de CodeTrace;",
                            "Las rutas de abajo son relativas a la raíz del proyecto de estudio de CodeTrace;")
                    .replace("`_pruebas/", "`tests/")
                    .replaceAll("`((?:inventory/|orders/)?[A-Za-z][A-Za-z0-9]*\\.java)`", "`src/$1`");
        }
        return explain(text);
    }
}
