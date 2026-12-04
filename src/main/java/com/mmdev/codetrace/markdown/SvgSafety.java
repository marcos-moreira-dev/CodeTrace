package com.mmdev.codetrace.markdown;

import java.io.ByteArrayInputStream;
import java.util.Locale;
import java.util.Set;
import javax.xml.parsers.DocumentBuilderFactory;
import org.w3c.dom.NamedNodeMap;
import org.w3c.dom.Node;

/**
 * Policy for SVG embedded as image data in the offline Markdown viewer.
 * Rejects active elements and resource references; only internal arrow
 * marker fragments are permitted. It is not a general-purpose SVG sanitizer.
 */
final class SvgSafety {
    private static final Set<String> BLOCKED_ELEMENTS = Set.of(
            "script", "foreignobject", "iframe", "object", "embed", "image",
            "use", "audio", "video", "a", "style", "animate", "animatemotion",
            "animatetransform", "set", "discard", "feimage");
    private static final Set<String> MARKER_ATTRIBUTES = Set.of(
            "marker-start", "marker-mid", "marker-end");

    private SvgSafety() {}

    static boolean accepts(byte[] payload) {
        try {
            var factory = DocumentBuilderFactory.newInstance();
            factory.setNamespaceAware(true);
            factory.setFeature("http://apache.org/xml/features/disallow-doctype-decl", true);
            factory.setFeature("http://xml.org/sax/features/external-general-entities", false);
            factory.setFeature("http://xml.org/sax/features/external-parameter-entities", false);
            factory.setXIncludeAware(false);
            factory.setExpandEntityReferences(false);
            var document = factory.newDocumentBuilder()
                    .parse(new ByteArrayInputStream(payload));
            var root = document.getDocumentElement();
            return "svg".equals(root.getLocalName()) && acceptsTree(document, 0);
        } catch (Exception problem) {
            return false;
        }
    }

    private static boolean acceptsTree(Node node, int depth) {
        // Avoid excessive recursive nesting in a reference supplied by another project.
        if (depth > 128 || node.getNodeType() == Node.PROCESSING_INSTRUCTION_NODE)
            return false;
        if (node.getNodeType() == Node.ELEMENT_NODE) {
            String name = node.getLocalName();
            if (name == null || BLOCKED_ELEMENTS.contains(name.toLowerCase(Locale.ROOT)))
                return false;
            NamedNodeMap attrs = node.getAttributes();
            for (int i = 0; i < attrs.getLength(); i++) {
                Node attribute = attrs.item(i);
                String attr = attribute.getNodeName().toLowerCase(Locale.ROOT);
                if (attr.equals("xmlns") || attr.startsWith("xmlns:")) continue;
                String value = attribute.getNodeValue().toLowerCase(Locale.ROOT);
                if (attr.startsWith("on") || attr.endsWith(":href") || attr.equals("href")
                        || value.contains("@import") || value.contains("javascript:")
                        || value.contains("https:") || value.contains("http:")
                        || value.contains("file:")) return false;

                if (value.contains("url(")) {
                    // Exact local fragment, never a file name, protocol or CSS expression.
                    if (!MARKER_ATTRIBUTES.contains(attr)
                            || !value.matches("url\\(#[a-z0-9_-]+\\)")) return false;
                }
                // CSS escape syntax and comments can obscure a URL or import.
                if (value.contains("\\") || value.contains("/*")) return false;
            }
        }
        for (Node child = node.getFirstChild(); child != null; child = child.getNextSibling())
            if (!acceptsTree(child, depth + 1)) return false;
        return true;
    }
}
