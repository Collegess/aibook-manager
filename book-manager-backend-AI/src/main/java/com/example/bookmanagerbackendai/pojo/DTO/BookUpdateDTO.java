package com.example.bookmanagerbackendai.pojo.DTO;

import lombok.Data;
import javax.validation.constraints.*;
import java.time.LocalDate;

@Data
public class BookUpdateDTO {
    @Size(max = 100)
    private String title;

    @Size(max = 100)
    private String author;

    @Pattern(regexp = "^[0-9]{10}|[0-9]{13}$", message = "ISBN格式错误")
    private String isbn;

    private Long categoryId;

    @Min(0)
    private Integer stock;

    private String description;

    @Size(max = 255)
    private String coverUrl;

    private LocalDate publishedDate;
}