package com.maxmccormick.bbb.domain.model;

import org.jspecify.annotations.Nullable;

/** A review to add for a dish at a restaurant. */
public record NewReview(long restaurantId, Score score, @Nullable String text) {}
