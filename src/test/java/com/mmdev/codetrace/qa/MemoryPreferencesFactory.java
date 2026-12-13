package com.mmdev.codetrace.qa;

import java.util.HashMap;
import java.util.Map;
import java.util.prefs.AbstractPreferences;
import java.util.prefs.BackingStoreException;
import java.util.prefs.Preferences;
import java.util.prefs.PreferencesFactory;

/**
 * Test-only preference store. No Windows registry, Unix preference file or
 * other user's data is read or modified. Semantics persist within one fork,
 * not across JVMs; native persistence requires separate Windows acceptance.
 */
public final class MemoryPreferencesFactory implements PreferencesFactory {
    private final Preferences user = new Node(null, "");
    private final Preferences system = new Node(null, "");

    @Override public Preferences userRoot() { return user; }
    @Override public Preferences systemRoot() { return system; }

    private static final class Node extends AbstractPreferences {
        private final Map<String, String> values = new HashMap<>();
        private final Map<String, Node> children = new HashMap<>();

        Node(Node parent, String name) { super(parent, name); }

        @Override protected void putSpi(String key, String value) {
            values.put(key, value);
        }

        @Override protected String getSpi(String key) { return values.get(key); }
        @Override protected void removeSpi(String key) { values.remove(key); }

        @Override protected void removeNodeSpi() throws BackingStoreException {
            values.clear();
            children.clear();
            Node parent = (Node) parent();
            if (parent != null) {
                synchronized (parent.lock) { parent.children.remove(name()); }
            }
        }

        @Override protected String[] keysSpi() { return values.keySet().toArray(String[]::new); }
        @Override protected String[] childrenNamesSpi() {
            return children.keySet().toArray(String[]::new);
        }
        @Override protected AbstractPreferences childSpi(String name) {
            return children.computeIfAbsent(name, key -> new Node(this, key));
        }
        @Override protected void syncSpi() {}
        @Override protected void flushSpi() {}
    }
}
