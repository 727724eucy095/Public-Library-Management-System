package com.examly.springapp.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;


import com.examly.springapp.model.Book;
import com.examly.springapp.service.BookService;

@RestController
@RequestMapping("/api/books")
public class BookController {
    private final BookService bookService;

    public BookController(BookService bookService){
        this.bookService=bookService;
    }
    
    @GetMapping
    public ResponseEntity <List<Book>> getAllBook(){
        try{
            List<Book> book=bookService.getAllBook();
            return ResponseEntity.status(HttpStatus.OK).body(book);
        }catch(Exception e){
            return ResponseEntity.status(HttpStatus.NO_CONTENT).build();
        }
    }

    @GetMapping("/{id}")
    public ResponseEntity <Book> getBookById(@PathVariable Long id){
        try{
            Book book=bookService.getBookById(id);
            return ResponseEntity.status(HttpStatus.OK).body(book);
        }catch(Exception e){
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }
    }
    
    @PostMapping
    public ResponseEntity <Book> addBook(@RequestBody Book book){
        try{
             Book savedbook= bookService.addBook(book);
            return ResponseEntity.status(HttpStatus.CREATED).body(savedbook);
        }catch(Exception e){
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }
    }

    @PutMapping("/{id}")
    public ResponseEntity <Book> updateBook(@PathVariable Long id,@RequestBody Book book){
        try{
        Book updateBook=bookService.updateBook(id,book);
        return ResponseEntity.status(HttpStatus.OK).body(updateBook);
        }catch(Exception e){
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }
    }

    @GetMapping("/category/{categoryName}")
    public List<Book> getBooksByCategoryName(@PathVariable String categoryName){
        return bookService.getBooksByCategoryName(categoryName);
    }

    @GetMapping("/title/{title}")
    public ResponseEntity<?> getBookByTitle(@PathVariable String title){
        List<Book> books=bookService.getBookByTitle(title);
        if(books==null || books.isEmpty()){
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body("No book found with title: "+title);
        }
        return ResponseEntity.ok(books);
    }
}
