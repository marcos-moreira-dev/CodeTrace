package com.mmdev.codetrace.languages;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class DelimiterIndexTest {
    @Test void findsInnermostPairAndAdjacentParentheses() {
        String source = "class A { void f() { if (ok) { work(); } } }";
        var index = new DelimiterIndex(source, "A.java");
        var inner = index.at(source.indexOf("work") + 1);
        assertEquals(source.indexOf('{', source.indexOf("if")), inner.openStart());
        assertEquals(source.indexOf('}', source.indexOf("work")), inner.closeStart());
        assertEquals(source.indexOf("()", source.indexOf("work")), index.at(source.indexOf("()", source.indexOf("work"))).openStart());
        assertTrue(inner.marks(inner.closeStart()));
        assertFalse(inner.marks(source.indexOf("work")));
    }

    @Test void ignoresRecognizedStringsAndComments() {
        String source = "void f() { String s = \"}\"; /* { */ work(); }";
        var index = new DelimiterIndex(source, "A.java");
        var pair = index.at(source.indexOf("work") + 1);
        assertEquals(source.indexOf('{'), pair.openStart());
        assertEquals(source.lastIndexOf('}'), pair.closeStart());
    }

    @Test void handlesHtmlVoidTagsAndQuotedAttributes() {
        String source = "<MAIN><section title=\">\"><input>Text</section></main>";
        var index = new DelimiterIndex(source, "index.html");
        var pair = index.at(source.indexOf("Text") + 1);
        assertEquals(source.indexOf("section"), pair.openStart());
        assertEquals(source.lastIndexOf("section"), pair.closeStart());
        assertFalse(pair.marks(source.indexOf("Text")));
    }

    @Test void xmlIsCaseSensitiveAndMalformedBracketsAreNotPaired() {
        assertNull(new DelimiterIndex("<A>text</a>", "test.xml").at(4));
        assertNull(new DelimiterIndex("([)]", "test.java").at(1));
    }

    @Test void cssMatchesActiveRuleAndNestedFunctionWithoutColoringItsBody() {
        String source = ".root { color: red; /* } */ width: calc(100% - 2px); }";
        var index = new DelimiterIndex(source, "classic.css");
        var rule = index.at(source.indexOf("red") + 1);
        assertEquals(source.indexOf('{'), rule.openStart());
        assertEquals(source.lastIndexOf('}'), rule.closeStart());
        assertFalse(rule.marks(source.indexOf("red")));
        var function = index.at(source.indexOf("100%") + 1);
        assertEquals(source.indexOf('('), function.openStart());
        assertEquals(source.indexOf(')'), function.closeStart());
        assertNull(index.adjacentAt(source.indexOf("red")));
    }

    @Test void pythonSupportsExplicitDelimitersWithoutInventingClosingBlocks() {
        String source = "def f():\n    values = [1, 2]\n    return values\n";
        var index = new DelimiterIndex(source, "test.py");
        assertEquals(source.indexOf('['), index.at(source.indexOf('1')).openStart());
        assertNull(index.at(source.indexOf("return") + 2));
    }

    @Test void usesUtf16OffsetsAndIgnoresUnsupportedFiles() {
        String source = "{😀value}";
        var index = new DelimiterIndex(source, "test.java");
        assertEquals(source.length() - 1, index.at(source.indexOf("value") + 1).closeStart());
        assertNull(new DelimiterIndex(source, "test.txt").at(4));
        assertNull(index.at(-1));
        assertNull(index.at(source.length() + 1));
    }
}
