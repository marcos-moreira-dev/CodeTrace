package com.mmdev.codetrace.library;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.HashSet;
import java.util.Set;
import org.json.JSONArray;

/** Shared test fixture for independent practice resources. */
final class PracticeFixtures {
    private PracticeFixtures() {}

    static Set<String> addedPaths() throws IOException {
        var rows = new JSONArray(Files.readString(
                Path.of("scripts/test-data/practice-resources.json")));
        Set<String> paths = new HashSet<>();
        for (int i = 0; i < rows.length(); i++) {
            if (!paths.add(rows.getJSONObject(i).getString("path"))) {
                throw new IOException("Duplicate practice fixture");
            }
        }
        return Set.copyOf(paths);
    }
}
