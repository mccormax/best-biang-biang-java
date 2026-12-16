package com.maxmccormick.bbb.domain.logic;

import org.jspecify.annotations.Nullable;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.MethodSource;

import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;
import java.util.List;
import java.util.Objects;
import java.util.regex.Pattern;

import static org.assertj.core.api.Assertions.assertThat;

/**
 * The seed stores r_key precomputed. Get-or-create (ADR-008) only finds a seeded restaurant if restaurantKey() still
 * produces exactly that key, and the TS and Kotlin backends write the same keys to the same database.
 */
class SeedRestaurantKeyTest {

    private static final String SEED = "/db/seed/V2__seed.sql";

    // (id, 'name', 'address' or NULL, 'key'); '' is an escaped quote inside an SQL string
    private static final Pattern ROW = Pattern.compile(
            "\\(\\d+, '((?:[^']|'')*)', (?:'((?:[^']|'')*)'|NULL), '((?:[^']|'')*)'\\),?");

    record SeedRestaurant(String name, @Nullable String address, String key) {}

    @ParameterizedTest
    @MethodSource("seedRestaurants")
    void restaurantKeyMatchesSeed(SeedRestaurant r) {
        assertThat(TextMatching.restaurantKey(r.name(), r.address())).isEqualTo(r.key());
    }

    /** Every row of the restaurant INSERT; fails on a row it can't parse rather than skipping it. */
    static List<SeedRestaurant> seedRestaurants() throws IOException {
        var sql = readSeed();
        var start = sql.indexOf("INSERT INTO restaurant ");
        var insert = sql.substring(start, sql.indexOf(';', start));

        return insert.lines()
                .map(String::strip)
                .filter(line -> line.startsWith("("))
                .map(line -> {
                    var m = ROW.matcher(line);
                    if (!m.matches()) throw new IllegalStateException("can't parse seed row: " + line);
                    return new SeedRestaurant(unquote(m.group(1)), m.group(2) == null ? null : unquote(m.group(2)),
                            unquote(m.group(3)));
                })
                .toList();
    }

    private static String readSeed() throws IOException {
        try (InputStream in = Objects.requireNonNull(SeedRestaurantKeyTest.class.getResourceAsStream(SEED), SEED)) {
            return new String(in.readAllBytes(), StandardCharsets.UTF_8);
        }
    }

    private static String unquote(String sqlString) {
        return sqlString.replace("''", "'");
    }
}
