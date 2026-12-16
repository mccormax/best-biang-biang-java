package com.maxmccormick.bbb.api;

import java.time.Instant;

import com.maxmccormick.bbb.domain.model.Review;
import org.jspecify.annotations.Nullable;

public record ReviewOutput(long id, int score, @Nullable String text, Instant createdAt) {
    static ReviewOutput from(Review review) {
        return new ReviewOutput(review.id(), review.score().value(), review.text(), review.createdAt());
    }
}

