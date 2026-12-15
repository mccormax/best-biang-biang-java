package com.maxmccormick.bbb.domain.model;

import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

import static org.assertj.core.api.Assertions.assertThatNoException;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

public class ScoreTest {

    @ParameterizedTest
    @ValueSource(ints = {0, 12})
    void rejectsScoresOutOfRange(int score) {
        assertThatThrownBy(() -> new Score(score))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("score");

    }

    @ParameterizedTest
    @ValueSource(ints = {1, 5, 11})
    void acceptsScoresInRange(int score) {
        assertThatNoException().isThrownBy(() -> new Score(score));
    }
}
