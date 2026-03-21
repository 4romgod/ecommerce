package com.gatherle.ecommerce.com.gatherle.ecommerce.repository;

import com.gatherle.ecommerce.com.gatherle.ecommerce.model.Category;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface CategoryRepository extends JpaRepository<Category, Long> {
    Category findByCategoryName(@NotBlank @Size(min = 3, message = "Category name must contain atleast 3 characters") String categoryName);
    // Spring Data JPA automatically creates the implementation at runtime
}
