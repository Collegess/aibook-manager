package com.example.bookmanagerbackendai.pojo.DTO;

import lombok.Data;
import javax.validation.constraints.*;
import java.time.LocalDate;

@Data
public class BookCreateDTO {

    @Size(max = 100, message = "书名长度不能超过100")
    private String title;

    @Size(max = 100, message = "作者名长度不能超过100")
    private String author;

    @Pattern(regexp = "^[0-9]{10}|[0-9]{13}$", message = "ISBN格式错误，应为10或13位数字")
    private String isbn;

    private Long categoryId;

    @Min(value = 0, message = "库存不能小于0")
    private Integer stock = 1;

    private String description;

    @Size(max = 255)
    private String coverUrl;

    private LocalDate publishedDate;
}