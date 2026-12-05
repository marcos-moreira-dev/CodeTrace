package com.mmdev.codetrace.reference;

import com.mmdev.codetrace.languages.LanguageRegistry;
import java.nio.file.Path;
import java.nio.file.Files;
import java.nio.file.LinkOption;
import java.util.Locale;
import java.util.Set;

/** Only supported source languages and Markdown are text transcription targets.  * <p><strong>Engineering rationale.</strong> Whether a file can be practiced is a language/type policy, not an indication that the source compiles. The reference remains consultable even when it does not map to an editable TypingSession, and eligibility should remain stable across different views.</p>
*/
public final class PracticeEligibility {
    // Reserved names for explanatory resources shipped with the study packs.
    // Ordinary README.md and Markdown practice files remain eligible.
    private static final Set<String> STUDY_GUIDES = Set.of(
            "BUILD_ORDER.MD", "COMO_CONSTRUIR_SOFTWARE.MD",
            "CRITERIO-DIDACTICO.MD", "AUDITORIA-ORDEN.MD", "EXPECTED.MD", "GUIA.MD", "GUIA.MARKDOWN", "DISENO.MD", "DISENO.MARKDOWN", "ORIGEN.MD", "DOMINIO.MD", "RESULTADOS.MD");

    private PracticeEligibility() {}

    public static boolean studyGuide(String filename) {
        return filename != null && STUDY_GUIDES.contains(filename.toUpperCase(Locale.ROOT));
    }

    /** In the integrated facturador, all Markdown is explanatory reference material. */
    public static boolean studyGuide(Path file) {
        if (file == null || file.getFileName() == null) return false;
        String name = file.getFileName().toString();
        return studyGuide(name) || ((name.toLowerCase(Locale.ROOT).endsWith(".md")
                || name.toLowerCase(Locale.ROOT).endsWith(".markdown"))
                && hasMarker(file, ".codetrace-facturador-study"));
    }

    private static boolean hasMarker(Path file, String marker) {
        for (Path parent = file.toAbsolutePath().normalize().getParent();
                parent != null; parent = parent.getParent()) {
            if (Files.isRegularFile(parent.resolve(marker), LinkOption.NOFOLLOW_LINKS)) return true;
        }
        return false;
    }

    public static boolean supports(String filename) {
        if (filename == null || filename.isBlank() || studyGuide(filename)) return false;
        return switch (LanguageRegistry.forFile(filename).name()) {
            case "Texto", "CSS", "JSON", "XML", "YAML", "Properties" -> false;
            default -> true;
        };
    }

    public static boolean supports(Path file) {
        if (file == null || file.getFileName() == null || studyGuide(file)) return false;
        String name = file.getFileName().toString().toLowerCase(Locale.ROOT);
        if (name.endsWith(".html") || name.endsWith(".htm") || name.endsWith(".css")) {
            // Only the Angular study collection opts into markup/style transcription.
            // The marker travels with a copied collection; no global settings change.
            return hasMarker(file, ".codetrace-angular-study")
                    || hasMarker(file, ".codetrace-facturador-study");
        }
        return supports(file.getFileName().toString());
    }
}
