package com.example.bookmanagerbackendai.ai.tool;

import com.example.bookmanagerbackendai.pojo.DTO.BookCreateDTO;
import com.example.bookmanagerbackendai.pojo.DTO.BookResponseDTO;
import com.example.bookmanagerbackendai.service.BookService;
import org.springframework.ai.tool.annotation.Tool;
import org.springframework.stereotype.Component;
import java.time.LocalDate;

@Component
public class AddBookTool {

    private final BookService bookService;

    public AddBookTool(BookService bookService) {
        this.bookService = bookService;
    }

    public record Request(String title, String author, String isbn,
                          Long categoryId, Integer stock, String description,
                          String coverUrl, String publishedDate) {}

    public record Response(String message, BookResponseDTO book) {}

    @Tool(description = "添加一本新图书，需要提供书名、作者、ISBN、分类ID、库存等信息")
    public Response execute(Request request) {
        BookCreateDTO dto = new BookCreateDTO();
        dto.setTitle(request.title);
        dto.setAuthor(request.author);
        dto.setIsbn(request.isbn);
        dto.setCategoryId(request.categoryId);
        dto.setStock(request.stock != null ? request.stock : 1);
        dto.setDescription(request.description);
        dto.setCoverUrl(request.coverUrl);
        if (request.publishedDate != null) {
            dto.setPublishedDate(LocalDate.parse(request.publishedDate));
        }
        BookResponseDTO saved = bookService.createBook(dto);
        return new Response("图书添加成功", saved);
    }
}