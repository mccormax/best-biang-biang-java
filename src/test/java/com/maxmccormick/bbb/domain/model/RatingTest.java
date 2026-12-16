package com.maxmccormick.bbb.domain.model;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.MethodSource;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.within;

class RatingTest {

    @Test
    void hasNoMeanOrMedianWithoutReviews() {
        var rating = Rating.from(List.of());

        assertThat(rating.reviewCount()).isZero();
        assertThat(rating.meanScore()).isNull();
        assertThat(rating.medianScore()).isNull();
        assertThat(rating.distribution().counts()).containsOnly(0);
    }

    @ParameterizedTest
    @MethodSource("cases")
    void computesMeanAndLowerMedian(Case c) {
        var rating = Rating.from(scores(c.scores()));

        assertThat(rating.reviewCount()).isEqualTo(c.scores().size());
        assertThat(rating.meanScore()).isCloseTo(c.expectedMean(), within(1e-9));
        assertThat(rating.medianScore()).isEqualTo(new Score(c.expectedMedian()));
    }

    static List<Case> cases() {
        return List.of(
                new Case(List.of(11), 11.0, 11),                 // a single review
                new Case(List.of(9, 2, 5), 16.0 / 3, 5),         // odd count, unsorted input
                new Case(List.of(3, 8), 5.5, 3),                 // even count: the lower of the two middle scores
                new Case(List.of(8, 3, 10, 1), 5.5, 3),          // even count, unsorted input
                new Case(List.of(7, 2, 7, 7), 5.75, 7),          // repeated scores
                new Case(List.of(1, 11), 6.0, 1)                 // both ends of the scale
        );
    }

    /** With an even count, the median is the lower of the two middle scores (SPEC FR-2). */
    record Case(List<Integer> scores, double expectedMean, int expectedMedian) {}

    @Test
    void includesTheScoreDistribution() {
        var scores = scores(List.of(2, 3, 3, 10));

        assertThat(Rating.from(scores).distribution()).isEqualTo(ScoreDistribution.from(scores));
    }

    static List<Score> scores(List<Integer> values) {
        return values.stream().map(Score::new).toList();
    }
}
