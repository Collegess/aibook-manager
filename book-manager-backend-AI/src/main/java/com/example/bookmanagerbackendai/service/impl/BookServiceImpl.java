package com.example.bookmanagerbackendai.service.impl;

import com.example.bookmanagerbackendai.exception.BusinessException;
import com.example.bookmanagerbackendai.repository.BookRepository;
import com.example.bookmanagerbackendai.repository.CategoryRepository;
import com.example.bookmanagerbackendai.pojo.DTO.BookCreateDTO;
import com.example.bookmanagerbackendai.pojo.DTO.BookResponseDTO;
import com.example.bookmanagerbackendai.pojo.DTO.BookUpdateDTO;
import com.example.bookmanagerbackendai.pojo.entity.Book;
import com.example.bookmanagerbackendai.service.BookService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class BookServiceImpl implements BookService {

    private final BookRepository bookRepository;
    private final CategoryRepository categoryRepository;  // 需要创建该 Repository

    @Override
    @Transactional
    public BookResponseDTO createBook(BookCreateDTO createDTO) {
        // 检查 ISBN 唯一性
        if (createDTO.getIsbn() != null && bookRepository.existsByIsbn(createDTO.getIsbn())) {
            throw new BusinessException("ISBN已存在: " + createDTO.getIsbn());
        }

        Book book = new Book();
        book.setTitle(createDTO.getTitle());
        book.setAuthor(createDTO.getAuthor());
        book.setIsbn(createDTO.getIsbn());
        book.setCategoryId(createDTO.getCategoryId());
        book.setStock(createDTO.getStock());
        book.setDescription(createDTO.getDescription());
        book.setCoverUrl(createDTO.getCoverUrl());
        book.setPublishedDate(createDTO.getPublishedDate());

        Book saved = bookRepository.save(book);
        return convertToResponseDTO(saved);
    }

    @Override
    @Transactional
    public BookResponseDTO updateBook(Long id, BookUpdateDTO updateDTO) {
        Book book = bookRepository.findById(id)
                .orElseThrow(() -> new BusinessException("图书不存在, id=" + id));

        // ISBN 唯一性校验（如果修改了 ISBN 且新 ISBN 已存在且不是当前图书）
        if (updateDTO.getIsbn() != null && !updateDTO.getIsbn().equals(book.getIsbn())) {
            if (bookRepository.existsByIsbnAndIdNot(updateDTO.getIsbn(), id)) {
                throw new BusinessException("ISBN已存在: " + updateDTO.getIsbn());
            }
            book.setIsbn(updateDTO.getIsbn());
        }

        book.setTitle(updateDTO.getTitle());
        book.setAuthor(updateDTO.getAuthor());
        book.setCategoryId(updateDTO.getCategoryId());
        book.setStock(updateDTO.getStock());
        book.setDescription(updateDTO.getDescription());
        book.setCoverUrl(updateDTO.getCoverUrl());
        book.setPublishedDate(updateDTO.getPublishedDate());

        Book updated = bookRepository.save(book);
        return convertToResponseDTO(updated);
    }

    @Override
    @Transactional
    public void deleteBook(Long id) {
        if (!bookRepository.existsById(id)) {
            throw new BusinessException("图书不存在, id=" + id);
        }
        bookRepository.deleteById(id);
    }

    @Override
    public BookResponseDTO getBookById(Long id) {
        Book book = bookRepository.findById(id)
                .orElseThrow(() -> new BusinessException("图书不存在, id=" + id));
        return convertToResponseDTO(book);
    }

    @Override
    public Page<BookResponseDTO> getAllBooks(Pageable pageable) {
        return bookRepository.findAll(pageable).map(this::convertToResponseDTO);
    }

    @Override
    public Page<BookResponseDTO> searchBooks(String title, String author, Long categoryId, Pageable pageable) {
        // 动态条件查询：使用 JPA Specification 或简单判断
        if (title != null && author != null && categoryId != null) {
            // 组合条件（实际可扩展 Specification，这里简化）
            return bookRepository.findByTitleContainingAndAuthorContaining(title, author, pageable)
                    .map(this::convertToResponseDTO);
        } else if (title != null && author != null) {
            return bookRepository.findByTitleContainingAndAuthorContaining(title, author, pageable)
                    .map(this::convertToResponseDTO);
        } else if (title != null) {
            return bookRepository.findByTitleContaining(title, pageable).map(this::convertToResponseDTO);
        } else if (author != null) {
            return bookRepository.findByAuthorContaining(author, pageable).map(this::convertToResponseDTO);
        } else if (categoryId != null) {
            return bookRepository.findByCategoryId(categoryId, pageable).map(this::convertToResponseDTO);
        } else {
            return getAllBooks(pageable);
        }
    }

    private BookResponseDTO convertToResponseDTO(Book book) {
        BookResponseDTO dto = new BookResponseDTO();
        dto.setId(book.getId());
        dto.setTitle(book.getTitle());
        dto.setAuthor(book.getAuthor());
        dto.setIsbn(book.getIsbn());
        dto.setCategoryId(book.getCategoryId());
        dto.setStock(book.getStock());
        dto.setDescription(book.getDescription());
        dto.setCoverUrl(book.getCoverUrl());
        dto.setPublishedDate(book.getPublishedDate());
        dto.setCreatedAt(book.getCreatedAt());

        // 填充分类名（如果 categoryId 存在）
        if (book.getCategoryId() != null) {
            categoryRepository.findById(book.getCategoryId()).ifPresent(cat -> dto.setCategoryName(cat.getName()));
        }
        return dto;
    }
}