package com.examly.springapp.service;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import com.examly.springapp.model.BookCategory;

public interface BookCategoryService {
    BookCategory createCategory(BookCategory bookCategory);
    List<BookCategory> getAllCategories();
    BookCategory updateBookCategory(Long id,BookCategory bookCategory);
    void deleteBookCategory(Long id);
    BookCategory getCategoryById(Long id);
    Page<BookCategory> getAllCategories(Pageable pageable);
} 
