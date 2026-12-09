package com.mmdev.codetrace.library;

/** Preserve the three-module architecture in the independent learner copy. */
final class FacturadorStudyLayout {
    private FacturadorStudyLayout() {}

    static String destination(String original) {
        if (original.startsWith("03-angular/")) return AngularStudyLayout.destination(original);
        if (original.startsWith("01-postgresql/")) {
            String name = original.substring("01-postgresql/".length());
            return "01-postgresql/" + (name.endsWith(".sql") ? "src/" : "docs/") + name;
        }
        if (original.equals("02-spring-boot/BUILD_ORDER.md"))
            return "02-spring-boot/docs/BUILD_ORDER.md";
        return original;
    }

    static boolean requiresAdaptation(String original) {
        return original.endsWith(".md") || original.equals("EVIDENCIAS-SHA256.txt")
                || (original.startsWith("03-angular/") && AngularStudyLayout.requiresAdaptation(original));
    }

    static String adapt(String original, String text) {
        if (original.startsWith("03-angular/") && AngularStudyLayout.requiresAdaptation(original))
            text = AngularStudyLayout.adapt(original, text);
        if (!original.endsWith(".md") && !original.equals("EVIDENCIAS-SHA256.txt")) return text;
        text = text.replace("03-angular/capturas", "03-angular/docs/capturas")
                .replace("03-angular/BUILD_ORDER.md", "03-angular/docs/BUILD_ORDER.md")
                .replace("03-angular/DISENO.md", "03-angular/docs/DISENO.md")
                .replace("01-postgresql/BUILD_ORDER.md", "01-postgresql/docs/BUILD_ORDER.md")
                .replace("02-spring-boot/BUILD_ORDER.md", "02-spring-boot/docs/BUILD_ORDER.md")
                .replaceAll("01-postgresql/(\\d{2}_[a-z_]+\\.sql)", "01-postgresql/src/$1")
                .replace("01-postgresql/$archivo", "01-postgresql/src/$archivo");
        if (original.equals("GUIA.md"))
            text = text.replace("Aplica los siete SQL de 01-postgresql", "Aplica los siete SQL de 01-postgresql/src")
                    .replace("## Mapa del proyecto", "## Mapa del proyecto\n\nSQL: src/ y docs/. Backend: estructura Maven original y docs/. Angular: src/, resources/, tests/ y docs/; configuración en la raíz.");
        if (original.equals("EJECUCION.md"))
            text = text.replace("Compara capturas/README.md dentro de 03-angular", "Compara docs/capturas/README.md dentro de 03-angular");
        if (original.equals("01-postgresql/BUILD_ORDER.md"))
            text = text.replace("## Preparación\n", "## Preparación\n\nLas fuentes se encuentran en src/; los nombres siguientes son relativos a esa carpeta.\n")
                    .replace("../EJECUCION.md", "../../EJECUCION.md")
                    .replace("../06-pruebas", "../../06-pruebas");
        if (original.equals("03-angular/BUILD_ORDER.md"))
            text = text.replace("Los archivos se encuentran en la raíz del módulo; conserva sus rutas.",
                            "Los archivos de configuración se encuentran en la raíz del módulo; las fuentes en src/, las pruebas en tests/ y los recursos en resources/. Las rutas de reconstrucción se interpretan desde la raíz del módulo.")
                    .replace("_pruebas", "tests")
                    .replace("capturas/README.md", "docs/capturas/README.md")
                    .replace("../EJECUCION.md", "../../EJECUCION.md")
                    .replace("npm start en esta carpeta", "npm start desde la raíz de 03-angular");
        if (original.equals("02-spring-boot/BUILD_ORDER.md"))
            text = text.replace("Copia pom.xml,", "Desde la raíz de 02-spring-boot, copia pom.xml,");
        return text;
    }
}
