// Copyright 2025-2026 Mohammad Saddam Hossain and the Testrium contributors
// SPDX-License-Identifier: Apache-2.0

package com.testrium.manager.util;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Set;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

class TagNormalizerTest {

    @Test
    @DisplayName("null input returns an empty set")
    void normalizeTags_nullInput_returnsEmptySet() {
        Set<String> result = TagNormalizer.normalizeTags(null);
        assertNotNull(result);
        assertTrue(result.isEmpty());
        assertEquals(Set.of(), result);
    }

    @Test
    @DisplayName("empty list returns an empty set")
    void normalizeTags_emptyList_returnsEmptySet() {
        Set<String> result = TagNormalizer.normalizeTags(Collections.emptyList());
        assertNotNull(result);
        assertTrue(result.isEmpty());
        assertEquals(Set.of(), result);
    }

    @Test
    @DisplayName("uppercase becomes lowercase")
    void normalizeTags_uppercase_becomesLowercase() {
        Set<String> result = TagNormalizer.normalizeTags(List.of("SMOKE", "Regression", "UI_TEST"));
        assertEquals(Set.of("smoke", "regression", "ui_test"), result);
    }

    @Test
    @DisplayName("surrounding whitespace is trimmed")
    void normalizeTags_surroundingWhitespace_isTrimmed() {
        Set<String> result = TagNormalizer.normalizeTags(List.of("  smoke  ", "\tregression\t", "  api "));
        assertEquals(Set.of("smoke", "regression", "api"), result);
    }

    @Test
    @DisplayName("duplicates after normalization collapse to one")
    void normalizeTags_duplicatesAfterNormalization_collapseToOne() {
        Set<String> result = TagNormalizer.normalizeTags(List.of("Smoke", "smoke", " SMOKE "));
        assertEquals(Set.of("smoke"), result);
    }

    @Test
    @DisplayName("blank and null entries are skipped")
    void normalizeTags_blankAndNullEntries_areSkipped() {
        List<String> input = Arrays.asList(null, "", "   ", "\t", "\n", "valid");
        Set<String> result = TagNormalizer.normalizeTags(input);
        assertEquals(Set.of("valid"), result);
    }

    @Test
    @DisplayName("a tag of exactly 50 characters is kept")
    void normalizeTags_tagOfExactly50Characters_isKept() {
        String tag50 = "a".repeat(50);
        Set<String> result = TagNormalizer.normalizeTags(List.of(tag50));
        assertEquals(Set.of(tag50), result);
    }

    @Test
    @DisplayName("a tag of 51 characters is dropped")
    void normalizeTags_tagOf51Characters_isDropped() {
        String tag51 = "a".repeat(51);
        Set<String> result = TagNormalizer.normalizeTags(List.of(tag51));
        assertNotNull(result);
        assertTrue(result.isEmpty());
        assertEquals(Set.of(), result);
    }
}
