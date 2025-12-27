package com.examly.springapp.service;

import java.util.List;

import com.examly.springapp.model.Book;


public interface BookService {
    List<Book> getAllBook();
    Book getBookById(Long id);
    Book addBook(Book book);
    Book updateBook(Long id,Book book);
    List<Book> getBooksByCategoryName(String categoryname);
    List<Book> getBookByTitle(String title);
}
