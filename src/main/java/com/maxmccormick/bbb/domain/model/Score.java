package com.maxmccormick.bbb.domain.model;

public record Score(int value) {
    public static final int MIN = 1, MAX = 11;

    public Score {
        if (value < MIN || value > MAX) {
            throw new IllegalArgumentException("score [%d] must be between %d and %d".formatted(value, MIN, MAX));
        }
    }
}
