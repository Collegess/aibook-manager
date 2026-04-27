package com.example.bookmanagerbackendai.repository;

import com.example.bookmanagerbackendai.pojo.entity.Book;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

@Repository
public interface BookRepository extends JpaRepository<Book, Long> {
    // 根据书名模糊查询（不分页时用 List，这里做分页示例）
    Page<Book> findByTitleContaining(String title, Pageable pageable);

    // 根据作者模糊查询
    Page<Book> findByAuthorContaining(String author, Pageable pageable);

    // 根据分类ID查询
    Page<Book> findByCategoryId(Long categoryId, Pageable pageable);

    // 组合条件查询：书名 AND 作者
    Page<Book> findByTitleContainingAndAuthorContaining(String title, String author, Pageable pageable);

    // 检查 ISBN 是否存在（用于创建/更新时唯一性校验）
    boolean existsByIsbn(String isbn);

    // 查询时排除自己（更新时用）
    boolean existsByIsbnAndIdNot(String isbn, Long id);
}