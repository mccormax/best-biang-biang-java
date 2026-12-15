package com.maxmccormick.bbb.domain.model;

/** How many reviews gave one particular score. */
public record ScoreCount(Score score, int count) {}
