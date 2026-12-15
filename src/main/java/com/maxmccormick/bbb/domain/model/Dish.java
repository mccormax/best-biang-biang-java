package com.maxmccormick.bbb.domain.model;

import org.jspecify.annotations.Nullable;

public record Dish(long id, String name, @Nullable String description) {}
