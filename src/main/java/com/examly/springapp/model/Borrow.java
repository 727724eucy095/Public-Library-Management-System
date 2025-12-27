package com.examly.springapp.model;

import java.sql.Date;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToOne;

@Entity
public class Borrow {
    @Id
    @GeneratedValue(strategy=GenerationType.IDENTITY)
    @Column(name="borrowId")
    private long borrowId;

    @Column(name="borrowDate")
    private Date borrowDate;

    @Column(name="returnDate")
    private Date returnDate;

    @ManyToOne
    @JoinColumn(name="book_Id",nullable = false)
    private Book book;

    @ManyToOne
    @JoinColumn(name="member_Id",nullable=false)
    private Member member;

    @OneToOne(mappedBy = "borrow",cascade = CascadeType.ALL)
    private Fine fine;


    public Borrow() {
    }


    

    public Borrow(Date borrowDate, Date returnDate, Book book, Member member, Fine fine) {
        this.borrowDate = borrowDate;
        this.returnDate = returnDate;
        this.book = book;
        this.member = member;
        this.fine = fine;
    }




    public long getBorrowId() {
        return borrowId;
    }




    public void setBorrowId(long borrowId) {
        this.borrowId = borrowId;
    }




    public Date getBorrowDate() {
        return borrowDate;
    }




    public void setBorrowDate(Date borrowDate) {
        this.borrowDate = borrowDate;
    }




    public Date getReturnDate() {
        return returnDate;
    }




    public void setReturnDate(Date returnDate) {
        this.returnDate = returnDate;
    }




    public Book getBook() {
        return book;
    }




    public void setBook(Book book) {
        this.book = book;
    }




    public Member getMember() {
        return member;
    }




    public void setMember(Member member) {
        this.member = member;
    }




    public Fine getFine() {
        return fine;
    }




    public void setFine(Fine fine) {
        this.fine = fine;
    }

    
    

}
