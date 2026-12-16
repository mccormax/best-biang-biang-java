package com.maxmccormick.bbb.domain.store;

import com.maxmccormick.bbb.domain.model.*;
import org.jspecify.annotations.Nullable;

import java.util.List;
import java.util.Optional;

public interface Store {

    public Optional<Dish> dish(long id);
    public List<Dish> listDishes();

    public Restaurant insertRestaurantIfAbsent(String name, String address, String key);
    public Optional<Restaurant> restaurant(long id);
    public List<Restaurant> listRestaurants();
    public Restaurant findRestaurantByKey(String key);

    public Offering getOrCreateOffering(long dishId, long restaurantId);
    public Offering offering(long id);
    public List<Offering> offeringsForDish(long dishId);

    public Review insertReview(long offeringId, Score score, @Nullable String text);
    public List<Review> reviewsForOffering(long offeringId);
}
