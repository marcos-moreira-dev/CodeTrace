package com.mmdev.codetrace.reference;

import com.mmdev.codetrace.languages.LanguageRegistry;
import java.nio.file.Path;
import java.util.Locale;
import java.util.Set;

/** Only supported source languages and Markdown are text transcription targets.  * <p><strong>Engineering rationale.</strong> Whether a file can be practiced is a language/type policy, not an indication that the source compiles. The reference remains consultable even when it does not map to an editable TypingSession, and eligibility should remain stable across different views.</p>
*/
public final class PracticeEligibility {
    // Reserved names for explanatory resources shipped with the study packs.
    // Ordinary README.md and Markdown practice files remain eligible.
    private static final Set<String> STUDY_GUIDES = Set.of(
            "BUILD_ORDER.MD", "COMO_CONSTRUIR_SOFTWARE.MD",
            "CRITERIO-DIDACTICO.MD", "AUDITORIA-ORDEN.MD", "EXPECTED.MD", "GUIA.MD", "GUIA.MARKDOWN");

    private PracticeEligibility() {}

    public static boolean studyGuide(String filename) {
        return filename != null && STUDY_GUIDES.contains(filename.toUpperCase(Locale.ROOT));
    }

    public static boolean supports(String filename) {
        if (filename == null || filename.isBlank() || studyGuide(filename)) return false;
        return switch (LanguageRegistry.forFile(filename).name()) {
            case "Texto", "CSS", "JSON", "XML", "YAML", "Properties" -> false;
            default -> true;
        };
    }

    public static boolean supports(Path file) {
        return file != null && file.getFileName() != null
                && supports(file.getFileName().toString());
    }
}
