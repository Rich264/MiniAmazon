package com.amz.amazon.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.amz.amazon.entity.Product;

@Repository
public interface ProductRepository extends JpaRepository<Product,Long> {

}
