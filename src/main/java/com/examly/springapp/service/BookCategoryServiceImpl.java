package com.examly.springapp.service;

import java.util.List;
import java.util.Optional;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import com.examly.springapp.model.BookCategory;
import com.examly.springapp.repository.BookCategoryRepo;

@Service
public class BookCategoryServiceImpl implements BookCategoryService {
    private final BookCategoryRepo bookCategoryRepo;
    public BookCategoryServiceImpl(BookCategoryRepo bookCategoryRepo){
        this.bookCategoryRepo=bookCategoryRepo;
    }
    public BookCategory createCategory(BookCategory bookCategory){
        return bookCategoryRepo.save(bookCategory);
    }
    
    public List<BookCategory> getAllCategories(){
        return bookCategoryRepo.findAll();
    }

    public BookCategory updateBookCategory(Long id,BookCategory updatedbookCategory){
        BookCategory existingBookCategory=bookCategoryRepo.findById(id)
        .orElseThrow(()->new RuntimeException ("BookCategory Not Found"));
        
        existingBookCategory.setCategoryName((updatedbookCategory.getCategoryName()));

        return bookCategoryRepo.save(existingBookCategory);
    }
    public void deleteBookCategory(Long id){
        if(!bookCategoryRepo.existsById(id)){
            throw new RuntimeException("BookCategory not found with id: "+id);
        }
        bookCategoryRepo.deleteById(id);
    }
    public BookCategory getCategoryById(Long id){
        Optional<BookCategory> bookCategory=bookCategoryRepo.findById(id);
        if(bookCategory.isPresent()){
            return bookCategory.get();
        }else{
            throw new RuntimeException("Book category not found");
        }
    }
    public Page<BookCategory> getAllCategories(Pageable pageable){
        return bookCategoryRepo.findAll(pageable);
    }
}
