package com.spring.repository;

import com.spring.entites.Product;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ProductRepository extends JpaRepository<Product, Long> {
    List<Product> findAllByOrderByCreatedAtDesc();

    @Query("SELECT p FROM Product p LEFT JOIN p.ratings r GROUP BY p ORDER BY AVG(r.stars) DESC")
    List<Product> findAllOrderByAverageRatingDesc();
}