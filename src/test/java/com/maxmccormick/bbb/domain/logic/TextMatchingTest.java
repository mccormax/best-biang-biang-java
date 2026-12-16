package com.maxmccormick.bbb.domain.logic;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import static com.maxmccormick.bbb.domain.logic.TextMatching.*;
import static org.assertj.core.api.Assertions.assertThat;

class TextMatchingTest {

    @ParameterizedTest
    @CsvSource(quoteCharacter = '"', textBlock = """
            Xi'an Taste, xiantaste
            Döner Kebab, donerkebab
            Brücken-Imbiss, bruckenimbiss
            Kantstraße 88, kantstrasse88
            KANTSTRAẞE 88, kantstrasse88
            '-!?, ""
            "",""
            """)
    void normalizesText(String input, String expected) {
        assertThat(normalize(input)).isEqualTo(expected);
    }

    @ParameterizedTest
    @CsvSource(quoteCharacter = '"', textBlock = """
            Xi'an Taste, xian, true
            Brücken-Imbiss, brucken imbiss, true
            Döner Kebab, ramen, false
            Lahmacun, "", true
            Lahmacun, - , true
            """)
    void matchesText(String input, String query, boolean expected) {
        assertThat(matches(input, query)).isEqualTo(expected);
    }

    @Test
    void shouldMatchSameNameAndAddress() {
        assertThat(
                restaurantKey("Xi'an Taste", "Kantstraße 12, 10623 Berlin")
        ).isEqualTo(
                restaurantKey("XIAN taste", "Kantstrasse 12 10623 Berlin")
        );
    }

    @Test
    void shouldTellSameNameAndDifferentAddressApart() {
        assertThat(
                restaurantKey("Red Lantern Noodle Bar", "Oranienstraße 12")
        ).isNotEqualTo(
                restaurantKey("Red Lantern Noodle Bar", "Kastanienallee 5")
        );
    }

    @Test
    void shouldKeepNameAndAddressApartToAvoidMerge() {
        assertThat(
                restaurantKey("ab", "c")
        ).isNotEqualTo(
                restaurantKey("a", "bc")
        );
    }

    @Test
    void shouldTreatMissingAddressAsEmpty() {
        assertThat(restaurantKey("Alpenstube", null)).isEqualTo("alpenstube|");
    }
}
