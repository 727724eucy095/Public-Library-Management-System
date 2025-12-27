package com.examly.springapp.model;

import java.util.List;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;

@Entity
public class Member {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name="memberId")
    private long memberId;

    @Column(name="name")
    private String name;

    @Column(name="phone",unique = true,nullable=false)
    private String phone;

    @Column(name="email")
    private String email;

    @OneToMany(mappedBy = "member",cascade = CascadeType.ALL)
    private List<Borrow> borrow;

    public Member() {
    }

    public Member(String name, String phone, String email, List<Borrow> borrow) {
        this.name = name;
        this.phone = phone;
        this.email = email;
        this.borrow = borrow;
    }

    public long getMemberId() {
        return memberId;
    }

    public void setMemberId(long memberId) {
        this.memberId = memberId;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public List<Borrow> getBorrow() {
        return borrow;
    }

    public void setBorrow(List<Borrow> borrow) {
        this.borrow = borrow;
    }


}
