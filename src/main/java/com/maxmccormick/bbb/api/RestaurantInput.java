package com.maxmccormick.bbb.api;

/** The address is required here, though seeded restaurants may have none (SPEC §4). */
public record RestaurantInput(String name, String address) {}
