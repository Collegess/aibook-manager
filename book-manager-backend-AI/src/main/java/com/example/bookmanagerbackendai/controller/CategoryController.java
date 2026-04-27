package com.example.bookmanagerbackendai.controller;

import com.example.bookmanagerbackendai.pojo.DTO.CategoryCreateDTO;
import com.example.bookmanagerbackendai.pojo.DTO.CategoryResponseDTO;
import com.example.bookmanagerbackendai.pojo.DTO.CategoryUpdateDTO;
import com.example.bookmanagerbackendai.service.CategoryService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import javax.validation.Valid;
import java.util.List;

@RestController
@RequestMapping("/categories")
@RequiredArgsConstructor
@Validated
public class CategoryController {

    private final CategoryService categoryService;

    @PostMapping
    public ResponseEntity<CategoryResponseDTO> createCategory(@Valid @RequestBody CategoryCreateDTO createDTO) {
        CategoryResponseDTO dto = categoryService.createCategory(createDTO);
        return new ResponseEntity<>(dto, HttpStatus.CREATED);
    }

    @PutMapping("/{id}")
    public ResponseEntity<CategoryResponseDTO> updateCategory(@PathVariable Long id,
                                                              @Valid @RequestBody CategoryUpdateDTO updateDTO) {
        CategoryResponseDTO dto = categoryService.updateCategory(id, updateDTO);
        return ResponseEntity.ok(dto);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteCategory(@PathVariable Long id) {
        categoryService.deleteCategory(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/{id}")
    public ResponseEntity<CategoryResponseDTO> getCategory(@PathVariable Long id) {
        CategoryResponseDTO dto = categoryService.getCategoryById(id);
        return ResponseEntity.ok(dto);
    }

    @GetMapping
    public ResponseEntity<List<CategoryResponseDTO>> listCategories() {
        List<CategoryResponseDTO> list = categoryService.getAllCategories();
        return ResponseEntity.ok(list);
    }
}