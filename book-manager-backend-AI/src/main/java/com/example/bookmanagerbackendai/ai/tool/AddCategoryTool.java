package com.example.bookmanagerbackendai.ai.tool;

import com.example.bookmanagerbackendai.pojo.DTO.CategoryCreateDTO;
import com.example.bookmanagerbackendai.pojo.DTO.CategoryResponseDTO;
import com.example.bookmanagerbackendai.service.CategoryService;
import org.springframework.context.annotation.Description;
import org.springframework.stereotype.Component;

import java.util.function.Function;

@Component
@Description("添加一个新的图书分类")
public class AddCategoryTool implements Function<AddCategoryTool.Request, AddCategoryTool.Response> {

    private final CategoryService categoryService;

    public AddCategoryTool(CategoryService categoryService) {
        this.categoryService = categoryService;
    }

    public record Request(String name, String description) {}
    public record Response(String message, CategoryResponseDTO category) {}

    @Override
    public Response apply(Request request) {
        CategoryCreateDTO dto = new CategoryCreateDTO();
        dto.setName(request.name);
        dto.setDescription(request.description);
        CategoryResponseDTO saved = categoryService.createCategory(dto);
        return new Response("分类添加成功", saved);
    }
}