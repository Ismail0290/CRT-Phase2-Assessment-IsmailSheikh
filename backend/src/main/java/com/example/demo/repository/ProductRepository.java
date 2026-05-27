package com.example.demo.repository;

import com.example.demo.entity.Product;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

public interface ProductRepository extends JpaRepository<Product, Long> {

	@Query("SELECT p FROM Product p WHERE p.price < :price AND p.category = :category")
	List<Product> findByPriceLessThanAndCategory(@Param("price") double price,
			@Param("category") String category);
}
