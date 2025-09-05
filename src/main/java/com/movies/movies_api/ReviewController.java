package com.movies.movies_api;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
public class ReviewController {
    @Autowired
    private ReviewService reviewService;
    @PostMapping("/api/movies/reviews")
    public ResponseEntity<Review> createReview(@RequestBody Map<String, String>  payload){
        return new ResponseEntity<Review>(reviewService.createReview(payload.get("reviewbody"), payload.get("imdbId")), HttpStatus.CREATED);
    }
}
