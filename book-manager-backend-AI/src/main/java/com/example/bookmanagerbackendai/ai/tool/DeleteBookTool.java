package com.example.bookmanagerbackendai.ai.tool;

import com.example.bookmanagerbackendai.service.BookService;
import org.springframework.context.annotation.Description;
import org.springframework.stereotype.Component;

import java.util.function.Function;

@Component
@Description("根据图书ID删除一本图书")
public class DeleteBookTool implements Function<DeleteBookTool.Request, DeleteBookTool.Response> {

    private final BookService bookService;

    public DeleteBookTool(BookService bookService) {
        this.bookService = bookService;
    }

    public record Request(Long bookId) {}
    public record Response(String message) {}

    @Override
    public Response apply(Request request) {
        bookService.deleteBook(request.bookId);
        return new Response("图书删除成功 (ID: " + request.bookId + ")");
    }
}