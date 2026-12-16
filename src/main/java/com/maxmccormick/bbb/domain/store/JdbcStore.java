package com.maxmccormick.bbb.domain.store;

import com.maxmccormick.bbb.domain.model.*;
import org.jspecify.annotations.Nullable;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public class JdbcStore implements Store {
    @Override
    public Optional<Dish> dish(long id) {
        return Optional.empty();
    }

    @Override
    public List<Dish> listDishes() {
        return List.of();
    }

    @Override
    public Restaurant insertRestaurantIfAbsent(String name, String address, String key) {
        return null;
    }

    @Override
    public Optional<Restaurant> restaurant(long id) {
        return Optional.empty();
    }

    @Override
    public List<Restaurant> listRestaurants() {
        return List.of();
    }

    @Override
    public Restaurant findRestaurantByKey(String key) {
        return null;
    }

    @Override
    public Offering getOrCreateOffering(long dishId, long restaurantId) {
        return null;
    }

    @Override
    public Offering offering(long id) {
        return null;
    }

    @Override
    public List<Offering> offeringsForDish(long dishId) {
        return List.of();
    }

    @Override
    public Review insertReview(long offeringId, Score score, @Nullable String reason) {
        return null;
    }

    @Override
    public List<Review> reviewsForOffering(long offeringId) {
        return List.of();
    }
}
