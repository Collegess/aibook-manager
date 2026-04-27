package com.example.bookmanagerbackendai.service.impl;

import com.example.bookmanagerbackendai.pojo.entity.Category;
import com.example.bookmanagerbackendai.exception.BusinessException;
import com.example.bookmanagerbackendai.pojo.DTO.CategoryCreateDTO;
import com.example.bookmanagerbackendai.pojo.DTO.CategoryResponseDTO;
import com.example.bookmanagerbackendai.pojo.DTO.CategoryUpdateDTO;
import com.example.bookmanagerbackendai.repository.CategoryRepository;
import com.example.bookmanagerbackendai.service.CategoryService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class CategoryServiceImpl implements CategoryService {

    private final CategoryRepository categoryRepository;

    @Override
    @Transactional
    public CategoryResponseDTO createCategory(CategoryCreateDTO createDTO) {
        // 检查名称是否重复
        if (categoryRepository.existsByName(createDTO.getName())) {
            throw new BusinessException("分类名称已存在: " + createDTO.getName());
        }

        Category category = new Category();
        category.setName(createDTO.getName());
        category.setDescription(createDTO.getDescription());

        Category saved = categoryRepository.save(category);
        return convertToDTO(saved);
    }

    @Override
    @Transactional
    public CategoryResponseDTO updateCategory(Long id, CategoryUpdateDTO updateDTO) {
        Category category = categoryRepository.findById(id)
                .orElseThrow(() -> new BusinessException("分类不存在, id=" + id));

        // 如果修改了名称且新名称已存在（排除自身）
        if (!category.getName().equals(updateDTO.getName()) &&
                categoryRepository.existsByNameAndIdNot(updateDTO.getName(), id)) {
            throw new BusinessException("分类名称已存在: " + updateDTO.getName());
        }

        category.setName(updateDTO.getName());
        category.setDescription(updateDTO.getDescription());

        Category updated = categoryRepository.save(category);
        return convertToDTO(updated);
    }

    @Override
    @Transactional
    public void deleteCategory(Long id) {
        if (!categoryRepository.existsById(id)) {
            throw new BusinessException("分类不存在, id=" + id);
        }
        // 可选：检查是否有图书关联该分类，如果有则阻止删除或抛出异常
        // 这里简单删除，如果需要更严格，可以通过 BookRepository 检查 countByCategoryId
        categoryRepository.deleteById(id);
    }

    @Override
    public CategoryResponseDTO getCategoryById(Long id) {
        Category category = categoryRepository.findById(id)
                .orElseThrow(() -> new BusinessException("分类不存在, id=" + id));
        return convertToDTO(category);
    }

    @Override
    public List<CategoryResponseDTO> getAllCategories() {
        return categoryRepository.findAll().stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }

    private CategoryResponseDTO convertToDTO(Category category) {
        CategoryResponseDTO dto = new CategoryResponseDTO();
        dto.setId(category.getId());
        dto.setName(category.getName());
        dto.setDescription(category.getDescription());
        return dto;
    }
}