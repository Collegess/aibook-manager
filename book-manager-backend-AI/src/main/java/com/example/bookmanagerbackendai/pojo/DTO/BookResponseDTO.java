package com.example.bookmanagerbackendai.pojo.DTO;

import lombok.Data;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Data
public class BookResponseDTO {
    private Long id;
    private String title;
    private String author;
    private String isbn;
    private Long categoryId;
    private String categoryName;   // 冗余分类名，避免频繁查询
    private Integer stock;
    private String description;
    private String coverUrl;
    private LocalDate publishedDate;
    private LocalDateTime createdAt;
}
