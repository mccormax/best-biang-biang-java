package com.maxmccormick.bbb.domain.model;

import org.jspecify.annotations.Nullable;

import java.util.List;
import java.util.OptionalDouble;

/**
 * An offering's rating. Mean and median are null when there are no reviews; the distribution always has 11 entries,
 * for scores 1 to 11.
 */
public record Rating(
        int reviewCount,
        @Nullable Double meanScore,
        @Nullable Score medianScore,
        ScoreDistribution distribution) {

    public static Rating from(List<Score> scores) {
        if (scores.isEmpty()) {
            return new Rating(0, null, null, ScoreDistribution.from(List.of()));
        }
        OptionalDouble avg = scores.stream()
                .mapToInt(Score::value)
                .average();
        double mean = avg.getAsDouble();
        int[] sorted = scores.stream().mapToInt(Score::value).sorted().toArray();
        int medianIndex = (sorted.length - 1) / 2;
        int median = sorted[medianIndex];

        return new Rating(scores.size(), mean, new Score(median), ScoreDistribution.from(scores));
    }
}
