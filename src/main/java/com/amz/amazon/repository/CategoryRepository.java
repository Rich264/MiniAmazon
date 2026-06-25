package com.amz.amazon.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.amz.amazon.entity.Category;

@Repository
public interface CategoryRepository extends JpaRepository<Category,Long>{

}
