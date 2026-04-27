package com.example.bookmanagerbackendai.controller;

import com.example.bookmanagerbackendai.pojo.DTO.BookCreateDTO;
import com.example.bookmanagerbackendai.pojo.DTO.BookResponseDTO;
import com.example.bookmanagerbackendai.pojo.DTO.BookUpdateDTO;
import com.example.bookmanagerbackendai.service.BookService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import javax.validation.Valid;

/**
 * 图书控制器
 * 提供图书的增删改查接口
 */
@RestController
@RequestMapping("/books")
@RequiredArgsConstructor
@Validated
public class BookController {

    private final BookService bookService;

    /**
     * 创建新图书
     * @param createDTO 图书创建请求数据
     * @return 创建的图书信息
     */
    @PostMapping
    public ResponseEntity<BookResponseDTO> createBook(@Valid @RequestBody BookCreateDTO createDTO) {
        BookResponseDTO dto = bookService.createBook(createDTO);
        return new ResponseEntity<>(dto, HttpStatus.CREATED);
    }

    /**
     * 更新图书信息
     * @param id 图书ID
     * @param updateDTO 图书更新请求数据
     * @return 更新后的图书信息
     */
    @PutMapping("/{id}")
    public ResponseEntity<BookResponseDTO> updateBook(@PathVariable Long id,
                                                      @Valid @RequestBody BookUpdateDTO updateDTO) {
        BookResponseDTO dto = bookService.updateBook(id, updateDTO);
        return ResponseEntity.ok(dto);
    }

    /**
     * 删除图书
     * @param id 图书ID
     * @return 无内容响应
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteBook(@PathVariable Long id) {
        bookService.deleteBook(id);
        return ResponseEntity.noContent().build();
    }

    /**
     * 根据ID获取图书详情
     * @param id 图书ID
     * @return 图书详细信息
     */
    @GetMapping("/{id}")
    public ResponseEntity<BookResponseDTO> getBook(@PathVariable Long id) {
        BookResponseDTO dto = bookService.getBookById(id);
        return ResponseEntity.ok(dto);
    }

    /**
     * 查询图书列表（支持分页和条件筛选）
     * @param title 书名（可选）
     * @param author 作者（可选）
     * @param categoryId 分类ID（可选）
     * @param pageable 分页参数，默认按ID降序排列，每页10条
     * @return 分页的图书列表
     */
    @GetMapping
    public ResponseEntity<Page<BookResponseDTO>> listBooks(
            @RequestParam(required = false) String title,
            @RequestParam(required = false) String author,
            @RequestParam(required = false) Long categoryId,
            @PageableDefault(size = 10, sort = "id", direction = Sort.Direction.DESC) Pageable pageable) {
        Page<BookResponseDTO> page = bookService.searchBooks(title, author, categoryId, pageable);
        return ResponseEntity.ok(page);
    }
}
