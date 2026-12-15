package com.maxmccormick.bbb.domain.model;

import java.util.List;
import java.util.stream.IntStream;

/**
 * Number of reviews per score. {@code counts} has one entry per score from {@link Score#MIN} to {@link Score#MAX}, in
 * order, so the score is implied by the position and can't be out of order.
 */
public record ScoreDistribution(List<Integer> counts) {
    static final int SIZE = Score.MAX - Score.MIN + 1;

    public ScoreDistribution {
        counts = List.copyOf(counts);
        if (counts.size() != SIZE) {
            throw new IllegalArgumentException("score counts: expected %d, got %d".formatted(SIZE, counts.size()));
        }
        if (counts.stream().anyMatch(count -> count < 0)) {
            throw new IllegalArgumentException("score counts must not be negative: " + counts);
        }
    }

    public static ScoreDistribution from(List<Score> scores) {
        var counts = new int[SIZE];
        scores.forEach(score -> counts[score.value() - Score.MIN]++);
        return new ScoreDistribution(IntStream.of(counts).boxed().toList());
    }

    /** One entry per score, in ascending score order, including scores with a count of 0. */
    public List<ScoreCount> scoreCounts() {
        return IntStream.range(0, SIZE)
                .mapToObj(i -> new ScoreCount(new Score(Score.MIN + i), counts.get(i)))
                .toList();
    }
}
