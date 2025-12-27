 package com.examly.springapp.model;

 import java.util.List;

import com.fasterxml.jackson.annotation.JsonIgnore;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
 import jakarta.persistence.Entity;
 import jakarta.persistence.GeneratedValue;
 import jakarta.persistence.GenerationType;
 import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;

@Entity
 public class BookCategory {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name="categoryId")
    private long categoryId;

    @Column(name="categoryName")
    private String categoryName;

    @OneToMany(mappedBy = "bookCategory" ,cascade=CascadeType.ALL)
    @JsonIgnore
    private List<Book> books;

     public BookCategory() {
     }

     public BookCategory(String categoryName, List<Book> books) {
        this.categoryName = categoryName;
        this.books = books;
     }

     public long getCategoryId() {
         return categoryId;
     }

     public void setCategoryId(long categoryId) {
         this.categoryId = categoryId;
     }

     public String getCategoryName() {
         return categoryName;
     }

     public void setCategoryName(String categoryName) {
         this.categoryName = categoryName;
     }

     public List<Book> getBooks() {
         return books;
     }

     public void setBooks(List<Book> books) {
         this.books = books;
     }

     
}
