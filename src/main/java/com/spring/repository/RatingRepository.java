package com.spring.repository;

import com.spring.entites.Rating;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import java.util.List;
import java.util.Optional;

@Repository
public interface RatingRepository extends JpaRepository<Rating, Long> {
    List<Rating> findByProductId(Long productId);

    List<Rating> findByUserId(Long userId);

    Optional<Rating> findByProductIdAndUserId(Long productId, Long userId);

    @Query("SELECT AVG(r.stars) FROM Rating r WHERE r.product.id = :productId")
    Double getAverageRatingByProductId(@Param("productId") Long productId);

    @Query("SELECT COUNT(r) FROM Rating r WHERE r.product.id = :productId")
    Integer getTotalRatingsByProductId(@Param("productId") Long productId);
}