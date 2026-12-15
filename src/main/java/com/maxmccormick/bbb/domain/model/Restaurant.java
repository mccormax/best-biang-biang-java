package com.maxmccormick.bbb.domain.model;

import org.jspecify.annotations.Nullable;

public record Restaurant(long id, String name, @Nullable String address) {}
