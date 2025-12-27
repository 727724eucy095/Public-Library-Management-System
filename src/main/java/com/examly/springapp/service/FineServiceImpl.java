package com.examly.springapp.service;

import java.util.List;

import org.springframework.stereotype.Service;


import com.examly.springapp.model.Fine;
import com.examly.springapp.repository.FineRepo;

@Service
public class FineServiceImpl implements FineService{
    private final FineRepo fineRepo;

    public FineServiceImpl(FineRepo fineRepo){
        this.fineRepo=fineRepo;
    }

    public Fine createFine(Fine fine){
        return fineRepo.save(fine);
    }

    public List<Fine> getAllFine(){
        return fineRepo.findAll();
    }

    public Fine updateFine(Long id,Fine updatedFine){
       Fine existingFine=fineRepo.findById(id)
        .orElseThrow(()->new RuntimeException ("Fine Not Found"));
        
        existingFine.setAmount((updatedFine.getAmount()));

        return fineRepo.save(existingFine);
    }

    public void deleteFine(Long id){
        if(!fineRepo.existsById(id)){
            throw new RuntimeException("Fine not found with id: "+id);
        }
        fineRepo.deleteById(id);
    }
}
