package com.maxmccormick.bbb.domain.model;

public sealed interface ReviewResult {
    record DishNotFound(long dishId) implements ReviewResult {}
    record RestaurantNotFound(long restaurantId) implements ReviewResult {}
    record ReviewLacksText(Score score) implements ReviewResult {}
    record Reviewed(Review review) implements ReviewResult {}
}
