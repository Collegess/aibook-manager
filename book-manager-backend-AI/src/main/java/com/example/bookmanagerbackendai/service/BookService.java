package com.example.bookmanagerbackendai.service;

import  com.example.bookmanagerbackendai.pojo.DTO.BookCreateDTO;
import com.example.bookmanagerbackendai.pojo.DTO.BookResponseDTO;
import com.example.bookmanagerbackendai.pojo.DTO.BookUpdateDTO;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface BookService {
    BookResponseDTO createBook(BookCreateDTO createDTO);
    BookResponseDTO updateBook(Long id, BookUpdateDTO updateDTO);
    void deleteBook(Long id);
    BookResponseDTO getBookById(Long id);
    Page<BookResponseDTO> getAllBooks(Pageable pageable);
    Page<BookResponseDTO> searchBooks(String title, String author, Long categoryId, Pageable pageable);
}