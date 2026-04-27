package com.example.bookmanagerbackendai.repository;

import com.example.bookmanagerbackendai.pojo.entity.Category;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface CategoryRepository extends JpaRepository<Category, Long> {
    // 检查分类名称是否已存在（用于创建和更新时唯一性校验）
    boolean existsByName(String name);
    boolean existsByNameAndIdNot(String name, Long id);
}