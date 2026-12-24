package com.advocate.service;

import java.util.List;
import java.util.Optional;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import com.advocate.entity.CaseDetails;
import com.advocate.exception.CaseNotFoundException;
import com.advocate.repository.CaseRepository;

@Service
public class CaseService {

    private final CaseRepository caseRepository;

    public CaseService(CaseRepository caseRepository) {
        this.caseRepository = caseRepository;
    }

    public List<CaseDetails> getAllCases() {
        return caseRepository.findAll();
    }



    
    


    
    
    public CaseDetails getCaseById(Long id) {

        return caseRepository.findById(id)
                .orElseThrow(() -> new CaseNotFoundException(
                        "Case not found with ID: " + id
                ));
    }

    public CaseDetails saveCase(CaseDetails caseDetails) {
        return caseRepository.save(caseDetails);
    }

    public void deleteCase(Long id) {
        caseRepository.deleteById(id);
    }
    
    
 // Update existing case
    public CaseDetails updateCase(Long id, CaseDetails updatedCase) {

        CaseDetails existingCase = caseRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "Case not found with ID: " + id
                ));

        existingCase.setCaseNumber(updatedCase.getCaseNumber());
        existingCase.setPetitioner(updatedCase.getPetitioner());
        existingCase.setStatus(updatedCase.getStatus());

        return caseRepository.save(existingCase);
    }

    


    
}