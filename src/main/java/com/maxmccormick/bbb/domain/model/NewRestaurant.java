package com.maxmccormick.bbb.domain.model;

/** A restaurant to add; unlike a stored {@link Restaurant}, it has no id and its address is required. */
public record NewRestaurant(String name, String address) {}
