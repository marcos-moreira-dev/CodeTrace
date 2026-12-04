package com.mmdev.codetrace.markdown;

import java.nio.charset.StandardCharsets;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class SvgSafetyTest {
    private boolean accepts(String svgBody) {
        return SvgSafety.accepts(("<svg xmlns=\"http://www.w3.org/2000/svg\">"
                + svgBody + "</svg>").getBytes(StandardCharsets.UTF_8));
    }

    @Test
    void allowsInternalArrowMarkersInTeachingDiagrams() {
        assertTrue(accepts("<defs><marker id=\"arrow\"><path d=\"M0 0L8 4L0 8Z\"/>"
                + "</marker></defs><path d=\"M0 0L50 0\" marker-end=\"url(#arrow)\"/>"));
    }

    @Test
    void rejectsRemoteAndLocalFileReferencesAndActiveElements() {
        for (String body : new String[]{
                "<path marker-end=\"url(https://example.org/a.svg#x)\"/>",
                "<path marker-end=\"url(other.svg#x)\"/>",
                "<path marker-end=\"url(#x) url(#y)\"/>",
                "<rect fill=\"url(#x)\"/>",
                "<use href=\"#x\"/>",
                "<image href=\"a.png\"/>",
                "<animate attributeName=\"href\" to=\"a.png\"/>",
                "<script>alert(1)</script>",
                "<rect onclick=\"x()\"/>",
                "<rect style=\"fill:u\\72l(#x)\"/>"
        }) assertFalse(accepts(body), body);
    }

    @Test
    void rejectsStylesheetProcessingInstructionOutsideRoot() {
        assertFalse(SvgSafety.accepts(("<?xml-stylesheet type=\"text/css\" href=\"remote.css\"?>"
                + "<svg xmlns=\"http://www.w3.org/2000/svg\"/>")
                .getBytes(StandardCharsets.UTF_8)));
    }

    @Test
    void rejectsDocumentType() {
        assertFalse(SvgSafety.accepts(("<!DOCTYPE svg [<!ENTITY a 'unsafe'>]>"
                + "<svg xmlns=\"http://www.w3.org/2000/svg\">&a;</svg>")
                .getBytes(StandardCharsets.UTF_8)));
    }
}
