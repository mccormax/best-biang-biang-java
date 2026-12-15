package com.maxmccormick.bbb.domain.model;

/** A dish served by a restaurant; reviews and ratings belong to an offering. */
public record Offering(long id, long dishId, long restaurantId) {}
