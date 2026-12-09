package com.mmdev.codetrace.library;

import java.util.Set;

/** Compact, reproducible learner layout; the validated original Angular labs remain intact. */
final class AngularStudyLayout {
    private static final Set<String> ROOT_CONFIG = Set.of("angular.json", "tsconfig.json",
            "package.json", "package-lock.json", "vitest.config.ts", "playwright.config.ts", "proxy.conf.json");

    private AngularStudyLayout() {}

    static String destination(String original) {
        int slash = original.indexOf('/');
        if (slash < 0) return original;
        String project = original.substring(0, slash + 1);
        String file = original.substring(slash + 1);
        if (ROOT_CONFIG.contains(file)) return original;
        if (file.startsWith("_pruebas/"))
            return project + "tests/" + file.substring("_pruebas/".length());
        if (file.startsWith("recursos/"))
            return project + "resources/" + file.substring("recursos/".length());
        if (file.startsWith("capturas/") || file.endsWith(".md")
                || file.endsWith(".svg") || file.endsWith(".png"))
            return project + "docs/" + file;
        return project + "src/" + file;
    }

    /** Adapt only paths that change in the independent learner copy. */
    static String adapt(String original, String text) {
        if (original.equals("GUIA.md")) {
            return text.replace("fuentes principales en la raíz, recursos locales, configuración, BUILD_ORDER.md, DISENO.md y pruebas.",
                            "fuentes en src/, recursos locales en resources/, documentación y capturas en docs/, pruebas en tests/ y configuración en la raíz.")
                    .replaceAll("]\\((\\d{2}-[^/]+/)(BUILD_ORDER|DOMINIO)\\.md\\)",
                            "]($1docs/$2.md)")
                    .replace("Abre capturas/README.md", "Abre docs/capturas/README.md")
                    .replace("Los 16 proyectos aprobaron en la ejecución", "Las referencias originales de los 16 proyectos aprobaron en la ejecución");
        }
        if (original.endsWith("/angular.json")) {
            return text.replace("\"sourceRoot\": \".\"", "\"sourceRoot\": \"src\"")
                    .replace("\"browser\": \"main.ts\"", "\"browser\": \"src/main.ts\"")
                    .replace("\"index\": \"index.html\"", "\"index\": \"src/index.html\"")
                    .replace("\"styles.css\"", "\"src/styles.css\"")
                    .replace("\"input\": \"recursos\"", "\"input\": \"resources\"");
        }
        if (original.endsWith("/tsconfig.json"))
            return text.replace("\"main.ts\"", "\"src/main.ts\"");
        if (original.endsWith("/vitest.config.ts") || original.endsWith("/playwright.config.ts"))
            return text.replace("_pruebas", "tests");
        if (original.contains("/_pruebas/")) {
            return text.replace("from '../", "from '../src/")
                    .replace("from \"../", "from \"../src/")
                    .replace("'capturas", "'docs/capturas")
                    .replace("\"capturas", "\"docs/capturas");
        }
        if (original.endsWith("/BUILD_ORDER.md")) {
            return text.replace("## Preparación\n", "## Preparación\n\nLas rutas de reconstrucción son relativas a la raíz del proyecto.\n")
                    .replace("`_pruebas/", "`tests/")
                    .replace("`recursos/", "`resources/")
                    .replaceAll("`((?!vitest\\.config\\.ts`|playwright\\.config\\.ts`)[A-Za-z][A-Za-z0-9.-]*\\.(?:ts|html|css))`", "`src/$1`");
        }
        return text;
    }

    static boolean requiresAdaptation(String original) {
        return original.equals("GUIA.md") || original.endsWith("/BUILD_ORDER.md")
                || original.endsWith("/angular.json") || original.endsWith("/tsconfig.json")
                || original.endsWith("/vitest.config.ts") || original.endsWith("/playwright.config.ts")
                || original.contains("/_pruebas/");
    }
}
