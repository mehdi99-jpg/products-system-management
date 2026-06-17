package com.mhyndi.activityn3.repository;

import com.mhyndi.activityn3.entity.Product;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProductRepository extends JpaRepository<Product, Long> {
}
