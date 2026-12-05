package com.mmdev.codetrace.languages;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import java.util.regex.Pattern;

/**
 * Immutable, approximate delimiter index over a source reference. It never
 * interprets user input or changes practice state. One linear preparation
 * permits constant-time caret queries; unsupported syntax is not validated.
 */
public final class DelimiterIndex {
    public record Pair(int openStart, int openEnd, int closeStart, int closeEnd) {
        public boolean marks(int offset) {
            return (offset >= openStart && offset < openEnd)
                    || (offset >= closeStart && offset < closeEnd);
        }
    }

    private record Opening(String name, int start, int end) {}
    private static final Set<String> BRACKET_LANGUAGES = Set.of(
            "Java", "Kotlin", "Python", "TypeScript", "JavaScript", "C/C++",
            "C#", "Go", "Ruby", "PowerShell", "Shell", "CSS", "JSON");
    private static final Set<String> VOID_HTML = Set.of("area", "base", "br",
            "col", "embed", "hr", "img", "input", "link", "meta", "param",
            "source", "track", "wbr");
    private static final Pattern MARKUP = Pattern.compile(
            "<!--[\\s\\S]*?-->|<!\\[CDATA\\[[\\s\\S]*?\\]\\]>|"
            + "<(/?)([A-Za-z_][\\w:.-]*)(?:[^<>\"']|\"[^\"]*\"|'[^']*')*>");
    private final Pair[] direct;
    private final Pair[] scope;

    public DelimiterIndex(String source, String filename) {
        LanguageSupport support = LanguageRegistry.forFile(filename);
        List<Pair> pairs;
        if ("XML".equals(support.name())) {
            String lower = filename.toLowerCase(Locale.ROOT);
            pairs = markupPairs(source, lower.endsWith(".html") || lower.endsWith(".htm"));
        } else if (BRACKET_LANGUAGES.contains(support.name())) {
            pairs = bracketPairs(source, support);
        } else {
            pairs = List.of();
        }
        direct = new Pair[source.length()];
        scope = new Pair[source.length() + 1];
        for (Pair pair : pairs) {
            Arrays.fill(direct, pair.openStart(), pair.openEnd(), pair);
            Arrays.fill(direct, pair.closeStart(), pair.closeEnd(), pair);
        }
        ArrayDeque<Pair> active = new ArrayDeque<>();
        for (int i = 0; i < direct.length; i++) {
            Pair pair = direct[i];
            if (pair != null && i == pair.openStart()) active.push(pair);
            scope[i] = active.peek();
            if (pair != null && i == pair.closeEnd() - 1) active.pop();
        }
    }

    /** Adjacent delimiters win; otherwise return the innermost complete pair. */
    public Pair at(int caret) {
        if (caret < 0 || caret >= scope.length) return null;
        Pair adjacent = adjacentAt(caret);
        return adjacent != null ? adjacent : scope[caret];
    }

    public Pair adjacentAt(int caret) {
        if (caret < 0 || caret >= scope.length) return null;
        if (caret < direct.length && direct[caret] != null) return direct[caret];
        return caret > 0 ? direct[caret - 1] : null;
    }

    private static List<Pair> bracketPairs(String source, LanguageSupport support) {
        boolean[] ignored = new boolean[source.length()];
        for (LanguageSupport.Token token : support.highlight(source)) {
            if (token.kind() == LanguageSupport.Kind.COMMENT
                    || token.kind() == LanguageSupport.Kind.STRING) {
                Arrays.fill(ignored, token.start(), token.end(), true);
            }
        }
        List<Pair> result = new ArrayList<>();
        ArrayDeque<Opening> stack = new ArrayDeque<>();
        for (int i = 0; i < source.length(); i++) {
            if (ignored[i]) continue;
            char ch = source.charAt(i);
            if (ch == '(' || ch == '[' || ch == '{') {
                stack.push(new Opening(String.valueOf(ch), i, i + 1));
            } else if (ch == ')' || ch == ']' || ch == '}') {
                String expected = ch == ')' ? "(" : ch == ']' ? "[" : "{";
                if (stack.isEmpty() || !stack.peek().name().equals(expected)) {
                    stack.clear();
                    continue;
                }
                Opening open = stack.pop();
                result.add(new Pair(open.start(), open.end(), i, i + 1));
            }
        }
        return result;
    }

    private static List<Pair> markupPairs(String source, boolean html) {
        List<Pair> result = new ArrayList<>();
        ArrayDeque<Opening> stack = new ArrayDeque<>();
        var matcher = MARKUP.matcher(source);
        String raw = null;
        while (matcher.find()) {
            if (matcher.group(2) == null) continue;
            String name = matcher.group(2);
            if (html) name = name.toLowerCase(Locale.ROOT);
            boolean closing = "/".equals(matcher.group(1));
            if (raw != null) {
                if (!closing || !raw.equals(name)) continue;
                raw = null;
            }
            if (closing) {
                if (stack.isEmpty() || !stack.peek().name().equals(name)) {
                    stack.clear();
                    continue;
                }
                Opening open = stack.pop();
                result.add(new Pair(open.start(), open.end(), matcher.start(2), matcher.end(2)));
            } else if (!matcher.group().endsWith("/>") && !(html && VOID_HTML.contains(name))) {
                stack.push(new Opening(name, matcher.start(2), matcher.end(2)));
                if (html && Set.of("script", "style", "textarea", "title").contains(name)) raw = name;
            }
        }
        return result;
    }
}
