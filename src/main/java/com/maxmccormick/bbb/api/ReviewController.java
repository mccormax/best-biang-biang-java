package com.maxmccormick.bbb.api;

import com.maxmccormick.bbb.domain.model.Review;
import com.maxmccormick.bbb.domain.model.ReviewResult.DishNotFound;
import com.maxmccormick.bbb.domain.model.ReviewResult.RestaurantNotFound;
import com.maxmccormick.bbb.domain.model.ReviewResult.ReviewLacksText;
import com.maxmccormick.bbb.domain.model.ReviewResult.Reviewed;
import com.maxmccormick.bbb.domain.model.Score;
import com.maxmccormick.bbb.domain.service.ReviewService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ProblemDetail;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import static org.springframework.http.HttpStatus.*;

@RestController
public class ReviewController {

    private final ReviewService reviewService;

    public ReviewController(ReviewService reviewService) {
        this.reviewService = reviewService;
    }

    @PostMapping("/dishes/{dishId}/reviews")
    ResponseEntity<?> createReview(@PathVariable long dishId, @RequestBody @Valid ReviewInput reviewInput) {
        var result = reviewService.createReview(
                dishId,
                reviewInput.restaurantId(),
                new Score(reviewInput.score()),
                reviewInput.text()
        );
        return switch (result) {
            case RestaurantNotFound(long restaurantId) ->
                    problemResponse(
                            BAD_REQUEST,
                            "Restaurant %d does not exist.".formatted(restaurantId)
                    );
            case DishNotFound(long resultDishId) ->
                    problemResponse(
                            NOT_FOUND,
                            "Dish %d was not found.".formatted(resultDishId)
                    );
            case ReviewLacksText(Score score) ->
                    problemResponse(
                            BAD_REQUEST,
                            "Review score of %d requires text saying what was wrong.".formatted(score.value())
                    );
            case Reviewed(Review review) ->
                    ResponseEntity.status(CREATED).body(ReviewOutput.from(review));
        };
    }

    private ResponseEntity<ProblemDetail> problemResponse(HttpStatus status, String detail) {
        return ResponseEntity.of(ProblemDetail.forStatusAndDetail(status, detail)).build();
    }
}
