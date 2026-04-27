package com.example.bookmanagerbackendai.service;

import com.example.bookmanagerbackendai.pojo.DTO.CategoryCreateDTO;
import com.example.bookmanagerbackendai.pojo.DTO.CategoryResponseDTO;
import com.example.bookmanagerbackendai.pojo.DTO.CategoryUpdateDTO;

import java.util.List;

public interface CategoryService {
    CategoryResponseDTO createCategory(CategoryCreateDTO createDTO);
    CategoryResponseDTO updateCategory(Long id, CategoryUpdateDTO updateDTO);
    void deleteCategory(Long id);
    CategoryResponseDTO getCategoryById(Long id);
    List<CategoryResponseDTO> getAllCategories();
}
