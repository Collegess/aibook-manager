package com.example.bookmanagerbackendai.ai.tool;

import com.example.bookmanagerbackendai.pojo.DTO.BookResponseDTO;
import com.example.bookmanagerbackendai.service.BookService;
import org.springframework.context.annotation.Description;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.function.Function;

@Component
@Description("根据书名、作者或分类ID搜索图书，返回符合条件的图书列表")
public class SearchBooksTool implements Function<SearchBooksTool.Request, SearchBooksTool.Response> {

    private final BookService bookService;

    public SearchBooksTool(BookService bookService) {
        this.bookService = bookService;
    }

    public record Request(String title, String author, Long categoryId) {}
    public record Response(String message, List<BookResponseDTO> books) {}

    @Override
    public Response apply(Request request) {
        Page<BookResponseDTO> page = bookService.searchBooks(
                request.title, request.author, request.categoryId,
                PageRequest.of(0, 20)
        );
        List<BookResponseDTO> books = page.getContent();
        String msg = books.isEmpty() ? "未找到符合条件的图书" : "找到 " + books.size() + " 本图书";
        return new Response(msg, books);
    }
}