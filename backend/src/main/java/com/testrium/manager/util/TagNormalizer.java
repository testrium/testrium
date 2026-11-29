// Copyright 2025-2026 Mohammad Saddam Hossain and the Testrium contributors
// SPDX-License-Identifier: Apache-2.0

package com.testrium.manager.util;

import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

public class TagNormalizer {

    private TagNormalizer() {
        // Utility class
    }

    public static Set<String> normalizeTags(List<String> tags) {
        if (tags == null) return new HashSet<>();
        return tags.stream()
                .filter(t -> t != null && !t.isBlank())
                .map(t -> t.toLowerCase().trim())
                .filter(t -> t.length() <= 50)
                .collect(Collectors.toSet());
    }
}
