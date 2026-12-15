package com.maxmccormick.bbb.domain.model;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.MethodSource;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.stream.IntStream;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

class ScoreDistributionTest {

    @ParameterizedTest
    @MethodSource("cases")
    void countsEachScore(Case c) {
        var scores = c.scores().stream().map(Score::new).toList();
        assertThat(ScoreDistribution.from(scores)).isEqualTo(distribution(c.expectedCounts()));
    }

    static List<Case> cases() {
        return List.of(
                new Case(List.of(), Map.of()),
                new Case(List.of(1, 1, 11, 11), Map.of(1, 2, 11, 2)),
                new Case(List.of(2, 3, 3, 10), Map.of(2, 1, 3, 2, 10, 1))
        );
    }

    /** Input scores, and the expected count per score; scores left out are expected to be 0. */
    record Case(List<Integer> scores, Map<Integer, Integer> expectedCounts) {}

    @Test
    void listsScoreCountsInAscendingScoreOrder() {
        var distribution = ScoreDistribution.from(List.of(new Score(5), new Score(11)));

        assertThat(distribution.scoreCounts())
                .extracting(sc -> sc.score().value())
                .containsExactlyElementsOf(IntStream.rangeClosed(Score.MIN, Score.MAX).boxed().toList());
        assertThat(distribution.scoreCounts())
                .filteredOn(sc -> sc.count() > 0)
                .containsExactly(new ScoreCount(new Score(5), 1), new ScoreCount(new Score(11), 1));
    }

    @Test
    void rejectsWrongNumberOfCounts() {
        var oneTooFew = Collections.nCopies(ScoreDistribution.SIZE - 1, 0);

        assertThatThrownBy(() -> new ScoreDistribution(oneTooFew))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("score counts");
    }

    @Test
    void rejectsNegativeCounts() {
        var counts = new ArrayList<>(Collections.nCopies(ScoreDistribution.SIZE, 0));
        counts.set(0, -1);

        assertThatThrownBy(() -> new ScoreDistribution(counts))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("negative");
    }

    static ScoreDistribution distribution(Map<Integer, Integer> countsByScore) {
        return new ScoreDistribution(IntStream.rangeClosed(Score.MIN, Score.MAX)
                .mapToObj(score -> countsByScore.getOrDefault(score, 0))
                .toList());
    }
}
