package com.maxmccormick.bbb.api;

import com.maxmccormick.bbb.domain.model.Score;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import org.jspecify.annotations.Nullable;

public record ReviewInput(
        long restaurantId,
        @Min(Score.MIN) @Max(Score.MAX) int score,
        @Nullable String text
) {}
