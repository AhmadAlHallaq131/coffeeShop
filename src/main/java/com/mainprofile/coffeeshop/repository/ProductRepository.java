package com.mainprofile.coffeeshop.repository;

import com.mainprofile.coffeeshop.model.Product;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProductRepository extends JpaRepository<Product, Integer> {
}
