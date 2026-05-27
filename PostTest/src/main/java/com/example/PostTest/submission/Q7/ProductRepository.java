package com.example.PostTest.submission.Q7;

import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

public interface ProductRepository extends JpaRepository<Product, Long> {

    @Query("select p from Product p where p.price < :maxPrice and p.category = :category")
    List<Product> findByPriceLessThanAndCategory(@Param("maxPrice") double maxPrice,
                                                @Param("category") String category);
}

