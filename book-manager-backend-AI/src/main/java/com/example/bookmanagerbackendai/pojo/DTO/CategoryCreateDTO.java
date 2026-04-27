package com.example.bookmanagerbackendai.pojo.DTO;

import lombok.Data;
import javax.validation.constraints.Size;

@Data
public class CategoryCreateDTO {
    @Size(max = 50, message = "分类名称长度不能超过50")
    private String name;

    @Size(max = 200, message = "描述长度不能超过200")
    private String description;
}
