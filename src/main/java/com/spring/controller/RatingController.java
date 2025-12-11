package com.spring.controller;

import com.spring.entites.RatingDTO;
import com.spring.entites.RatingRequest;
import com.spring.service.RatingService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/ratings")
@RequiredArgsConstructor
@CrossOrigin(origins = "http://localhost:4200")
public class RatingController {

    private final RatingService ratingService;

    @PostMapping
    public ResponseEntity<RatingDTO> rateProduct(@RequestBody RatingRequest request) {
        return ResponseEntity.ok(ratingService.rateProduct(request));
    }

        @GetMapping("/product/{productId}")
    public ResponseEntity<List<RatingDTO>> getRatingsByProduct(@PathVariable Long productId) {
        return ResponseEntity.ok(ratingService.getRatingsByProduct(productId));
    }

    @GetMapping("/user/{userId}")
    public ResponseEntity<List<RatingDTO>> getRatingsByUser(@PathVariable Long userId) {
        return ResponseEntity.ok(ratingService.getRatingsByUser(userId));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteRating(@PathVariable Long id) {
        ratingService.deleteRating(id);
        return ResponseEntity.noContent().build();
    }
}
