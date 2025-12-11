package com.spring.service;

import com.spring.entites.*;

import com.spring.repository.ProductRepository;
import com.spring.repository.RatingRepository;
import com.spring.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.Base64;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class RatingService {

    private final RatingRepository ratingRepository;
    private final ProductRepository productRepository;
    private final UserRepository userRepository;

    public RatingDTO rateProduct(RatingRequest request) {
        Product product = productRepository.findById(request.getProductId())
                .orElseThrow(() -> new RuntimeException("Product not found"));

        User user = userRepository.findById(request.getUserId())
                .orElseThrow(() -> new RuntimeException("User not found"));

        // Check if user already rated this product
        Optional<Rating> existingRating = ratingRepository
                .findByProductIdAndUserId(request.getProductId(), request.getUserId());

        Rating rating;
        if (existingRating.isPresent()) {
            // Update existing rating
            rating = existingRating.get();
            rating.setStars(request.getStars());
        } else {
            // Create new rating
            rating = Rating.builder()
                    .stars(request.getStars())
                    .product(product)
                    .user(user)
                    .build();
        }

        Rating savedRating = ratingRepository.save(rating);
        return mapToDTO(savedRating);
    }

    public List<RatingDTO> getRatingsByProduct(Long productId) {
        return ratingRepository.findByProductId(productId)
                .stream()
                .map(this::mapToDTO)
                .collect(Collectors.toList());
    }

    public List<RatingDTO> getRatingsByUser(Long userId) {
        return ratingRepository.findByUserId(userId)
                .stream()
                .map(this::mapToDTO)
                .collect(Collectors.toList());
    }

    public void deleteRating(Long id) {
        ratingRepository.deleteById(id);
    }

    private RatingDTO mapToDTO(Rating rating) {
        String userPictureBase64 = null;
        if (rating.getUser().getPicture() != null) {
            userPictureBase64 = Base64.getEncoder().encodeToString(rating.getUser().getPicture());
        }

        return RatingDTO.builder()
                .id(rating.getId())
                .stars(rating.getStars())
                .productId(rating.getProduct().getId())
                .productName(rating.getProduct().getName())
                .userId(rating.getUser().getId())
                .username(rating.getUser().getUsername())
                .userPictureBase64(userPictureBase64)
                .createdAt(rating.getCreatedAt())
                .build();
    }
}
