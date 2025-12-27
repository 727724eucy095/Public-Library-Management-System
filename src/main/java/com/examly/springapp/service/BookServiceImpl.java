package com.examly.springapp.service;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.examly.springapp.model.Book;
import com.examly.springapp.repository.BookRepo;

@Service
public class BookServiceImpl implements BookService{
    private final BookRepo bookRepo;

    public BookServiceImpl(BookRepo bookRepo){
        this.bookRepo=bookRepo;
    }


    public List<Book> getAllBook(){
        return bookRepo.findAll();
    }
    public Book getBookById(Long id){
        Optional<Book> book=bookRepo.findById(id);
        if(book.isPresent()){
            return book.get();
        }else{
            throw new RuntimeException("Book not found with id");
        }
    }
    public Book addBook(Book book){
        return bookRepo.save(book);
    }

    public Book updateBook(Long id,Book updatedbook){
        Book existingBook=bookRepo.findById(id)
        .orElseThrow(()->new RuntimeException("Book not found"));

        existingBook.setTitle((updatedbook.getTitle()));
        existingBook.setAuthor((updatedbook.getAuthor()));

        return bookRepo.save(existingBook);
    }

    public List<Book> getBooksByCategoryName(String categoryname){
        return bookRepo.findByBookCategory_CategoryName(categoryname);
    }

    public List<Book> getBookByTitle(String title){
        return bookRepo.findByTitle(title);
    }
}
