 package com.examly.springapp.model;

 import java.util.List;

import com.fasterxml.jackson.annotation.JsonIgnore;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
 import jakarta.persistence.Entity;
 import jakarta.persistence.GeneratedValue;
 import jakarta.persistence.GenerationType;
 import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;


 @Entity
 public class Book {
      @Id
     @GeneratedValue(strategy = GenerationType.IDENTITY)
     @Column(name="bookId")
     private long bookId;

     @Column(name="title")
     private String title;

     @Column(name="author")
     private String author;

     @Column(name="available")
     private Boolean available;
    
     @ManyToOne
     @JoinColumn(name="category_id",nullable=false)
     private BookCategory bookCategory;

     @OneToMany(mappedBy = "book",cascade = CascadeType.ALL)
     @JsonIgnore
     private List<Borrow> borrow;


     public Book() {
     }

   
    public Book(String title, String author, Boolean available, BookCategory bookCategory, List<Borrow> borrow) {
        this.title = title;
        this.author = author;
        this.available = available;
        this.bookCategory = bookCategory;
        this.borrow = borrow;
    }


    public long getBookId() {
        return bookId;
    }

    public void setBookId(long bookId) {
        this.bookId = bookId;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getAuthor() {
        return author;
    }

    public void setAuthor(String author) {
        this.author = author;
    }

    public Boolean getAvailable() {
        return available;
    }

    public void setAvailable(Boolean available) {
        this.available = available;
    }

    public BookCategory getBookCategory() {
        return bookCategory;
    }

    public void setBookCategory(BookCategory bookCategory) {
        this.bookCategory = bookCategory;
    }


    public List<Borrow> getBorrow() {
        return borrow;
    }


    public void setBorrow(List<Borrow> borrow) {
        this.borrow = borrow;
    }

    
    

 }
