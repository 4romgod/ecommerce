package com.gatherle.ecommerce.com.gatherle.ecommerce.repository;

import com.gatherle.ecommerce.com.gatherle.ecommerce.model.Category;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface CategoryRepository extends JpaRepository<Category, Long> {
    // Spring Data JPA automatically creates the implementation at runtime
}
