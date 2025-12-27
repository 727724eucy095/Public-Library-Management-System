package com.examly.springapp.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.examly.springapp.model.Borrow;
import com.examly.springapp.service.BorrowService;

@RestController
@RequestMapping("/api/borrows")
public class BorrowController {
    private final BorrowService borrowService;

    public BorrowController(BorrowService borrowService){
        this.borrowService=borrowService;
    }
    @GetMapping("/{id}")
    public ResponseEntity <Borrow> getBorrowById(@PathVariable long id){
        try{
        Borrow borrow=borrowService.getBorrowById(id);
        return ResponseEntity.status(HttpStatus.OK).body(borrow);
        }catch(Exception e){
        return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
    }
    }
}
