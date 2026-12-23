package com.advocate.service;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.advocate.entity.CaseDetails;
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

    public Optional<CaseDetails> getCaseById(Long id) {
        return caseRepository.findById(id);
    }

    public CaseDetails saveCase(CaseDetails caseDetails) {
        return caseRepository.save(caseDetails);
    }

    public void deleteCase(Long id) {
        caseRepository.deleteById(id);
    }
}