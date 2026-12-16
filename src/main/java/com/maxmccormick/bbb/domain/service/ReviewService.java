package com.maxmccormick.bbb.domain.service;

import com.maxmccormick.bbb.domain.model.ReviewResult;
import com.maxmccormick.bbb.domain.model.ReviewResult.DishNotFound;
import com.maxmccormick.bbb.domain.model.ReviewResult.RestaurantNotFound;
import com.maxmccormick.bbb.domain.model.ReviewResult.ReviewLacksText;
import com.maxmccormick.bbb.domain.model.ReviewResult.Reviewed;
import com.maxmccormick.bbb.domain.model.Score;
import com.maxmccormick.bbb.domain.store.Store;
import org.jspecify.annotations.Nullable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class ReviewService {
    private final Store store;

    public ReviewService(Store store) {
        this.store = store;
    }

    @Transactional
    public ReviewResult createReview(long dishId, long restaurantId, Score score, @Nullable String text) {
        if (score.requiresText() && (text == null || text.isBlank())) {
            return new ReviewLacksText(score);
        }
        if (store.dish(dishId).isEmpty()) {
            return new DishNotFound(dishId);
        }
        if (store.restaurant(restaurantId).isEmpty()) {
            return new RestaurantNotFound(restaurantId);
        }
        var offering = store.getOrCreateOffering(dishId, restaurantId);
        return new Reviewed(store.insertReview(offering.id(), score, text));
    }
}
