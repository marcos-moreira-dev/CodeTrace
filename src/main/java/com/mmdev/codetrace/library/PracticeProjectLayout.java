package com.mmdev.codetrace.library;

/** Only the integrated projects need a source/documentation split.
 *  Keeping the original subtree intact preserves imports, packages and headers. */
final class PracticeProjectLayout {
    static final String TRACK = "05-patrones-diseno-counter-strike/";
    private PracticeProjectLayout() {}

    static String source(String original) {
        return original.startsWith(TRACK)
                ? TRACK + "src/" + original.substring(TRACK.length()) : original;
    }

    static String guide(String original) {
        return original.startsWith(TRACK)
                ? TRACK + "docs/" + original.substring(TRACK.length()) : original;
    }

    static String adaptGuide(String original, String text) {
        if (!original.startsWith(TRACK) || !original.endsWith(".md")) return text;
        String local = original.substring(TRACK.length());
        if (!local.equals("BUILD_ORDER.md") && !local.endsWith("/BUILD_ORDER.md")) return text;
        int headingEnd = text.indexOf('\n');
        String sourceFolder = local.equals("BUILD_ORDER.md") ? "src/"
                : "src/" + local.substring(0, local.lastIndexOf('/') + 1);
        String note = "\n\n## Organización del proyecto de estudio\n\n"
                + "La raíz de este proyecto contiene src/ (fuentes) y docs/ (guías y diagramas). "
                + "Las rutas de código, órdenes de reconstrucción y comandos de esta guía "
                + "se interpretan desde " + sourceFolder + ", no desde la carpeta de documentación. "
                + "Abre esa carpeta de código en tu copia de trabajo antes de ejecutar los comandos. "
                + "Las guías y los diagramas se consultan en docs/; se conservan los nombres, "
                + "paquetes y rutas relativas originales del código.\n";
        return headingEnd < 0 ? text + note : text.substring(0, headingEnd)
                + note + text.substring(headingEnd);
    }
}
