package com.examly.springapp.service;

import java.util.Optional;

import org.springframework.stereotype.Service;

import com.examly.springapp.model.Borrow;
import com.examly.springapp.repository.BorrowRepo;

@Service
public class BorrowServiceImpl implements BorrowService{
    private final BorrowRepo borrowRepo;

    public BorrowServiceImpl(BorrowRepo borrowRepo){
        this.borrowRepo=borrowRepo;
    }
    public Borrow getBorrowById(Long id){
        Optional<Borrow> borrow=borrowRepo.findById(id);
        if(borrow.isPresent()){
            return borrow.get();
        }else{
            throw new RuntimeException("Borrow not found");
        }
    }
}
