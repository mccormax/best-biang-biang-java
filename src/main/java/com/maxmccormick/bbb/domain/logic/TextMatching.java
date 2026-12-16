package com.maxmccormick.bbb.domain.logic;

import org.jspecify.annotations.Nullable;

import java.text.Normalizer;
import java.util.Locale;
import java.util.regex.Pattern;

/** The text matching rules for search and duplicate detection (SPEC FR-7). */
public final class TextMatching {

    private static final Pattern DIACRITICS = Pattern.compile("\\p{M}+");
    private static final Pattern NON_ALPHANUMERIC = Pattern.compile("[^\\p{L}\\p{N}]+");

    private TextMatching() {}

    public static String normalize(String value) {
        return Normalizer
                .normalize(value, Normalizer.Form.NFD)
                .transform(s -> DIACRITICS.matcher(s).replaceAll(""))
                .toLowerCase(Locale.ROOT) // before the "ß" step: it turns the capital "ẞ" into "ß"
                .replace("ß", "ss")
                .transform(s -> NON_ALPHANUMERIC.matcher(s).replaceAll(""));
    }

    /** A query that normalizes to empty text matches everything. */
    public static boolean matches(String text, String query) {
        return normalize(text).contains(normalize(query));
    }

    /**
     * Duplicate detection key (ADR-008). Normalized text has only letters and digits, so {@code |} can't occur in
     * either half and keys can't collide across the separator.
     */
    public static String restaurantKey(String name, @Nullable String address) {
        return normalize(name) + "|" + (address != null ? normalize(address) : "");
    }
}
