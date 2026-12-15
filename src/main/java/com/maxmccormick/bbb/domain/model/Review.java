package com.maxmccormick.bbb.domain.model;

import java.time.Instant;
import org.jspecify.annotations.Nullable;

public record Review(long id, long offeringId, Score score, @Nullable String text, Instant createdAt) {}
