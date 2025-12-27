package com.examly.springapp.controller;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.examly.springapp.model.BookCategory;
import com.examly.springapp.service.BookCategoryService;

@RestController
@RequestMapping("/api/book-categories")
public class BookCategoryController {
    private final BookCategoryService bookCategoryService;

    public BookCategoryController(BookCategoryService bookCategoryService){
        this.bookCategoryService=bookCategoryService;
    }
    @PostMapping
    public ResponseEntity<BookCategory> createCategory(@RequestBody BookCategory bookCategory){
        try{
        BookCategory savedBookCategory=bookCategoryService.createCategory(bookCategory);
        return ResponseEntity.status(HttpStatus.CREATED).body(savedBookCategory);
        }catch(Exception e){
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).build();
        }
    }
    @GetMapping
    public ResponseEntity <List<BookCategory>> getAllCategories(){
            List<BookCategory> bookCategories=bookCategoryService.getAllCategories();
            if(bookCategories.isEmpty()){
                return ResponseEntity.noContent().build();
            }else{
                return ResponseEntity.ok(bookCategories);
            }
    }
    @PutMapping("/{id}")
    public ResponseEntity <BookCategory> updateBookCategory(@PathVariable Long id,@RequestBody BookCategory bookCategory){
        try{
        BookCategory updateBookCategory=bookCategoryService.updateBookCategory(id,bookCategory);
        return ResponseEntity.status(HttpStatus.OK).body(updateBookCategory);
        }catch(RuntimeException e){
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }
    }
    @DeleteMapping("/{id}")
    public ResponseEntity <Void> deleteBookCategory(@PathVariable Long id){
        try{
            bookCategoryService.deleteBookCategory(id);
            return ResponseEntity.status(HttpStatus.NO_CONTENT).build();
        }catch(RuntimeException e){
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }catch(Exception e){
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }
    @GetMapping("/{id}")
    public ResponseEntity <Object> getCategoryById(@PathVariable Long id){
        try{
            BookCategory bookCategory=bookCategoryService.getCategoryById(id);
            return ResponseEntity.ok(bookCategory);
        }catch(RuntimeException e){
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Book category not found");
        }
    }
    @GetMapping("/page/{page}/{size}")
    public ResponseEntity <Page<BookCategory>> getAllCategoriesPaginated(
        @PathVariable int page,
       @PathVariable int size
    ){
        try{
            Pageable pageable=PageRequest.of(page,size);
            Page<BookCategory> bookpaging=bookCategoryService.getAllCategories(pageable);
            return ResponseEntity.status(HttpStatus.OK).body(bookpaging);
        }catch(Exception e){
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }
}
