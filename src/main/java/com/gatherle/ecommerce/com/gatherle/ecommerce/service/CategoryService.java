package com.gatherle.ecommerce.com.gatherle.ecommerce.service;

import com.gatherle.ecommerce.com.gatherle.ecommerce.payload.CategoryDTO;
import com.gatherle.ecommerce.com.gatherle.ecommerce.payload.CategoryResponse;

public interface CategoryService {
    CategoryDTO createCategory(CategoryDTO categoryDTO);
    CategoryResponse getAllCategories(Integer pageNumber, Integer pageSize, String sortBy, String sortOrder);
    CategoryDTO updateCategory(CategoryDTO categoryDTO, Long categoryId);
    CategoryDTO deleteCategory(Long categoryId);
}
