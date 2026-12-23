package com.advocate.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.advocate.entity.CaseDetails;
import com.advocate.service.CaseService;

@RestController
@RequestMapping("/api/cases")
public class CaseController {

    private final CaseService caseService;

    public CaseController(CaseService caseService) {
        this.caseService = caseService;
    }

    @GetMapping
    public ResponseEntity<List<CaseDetails>> getAllCases() {

        return ResponseEntity.ok(
                caseService.getAllCases()
        );
    }

    @GetMapping("/{id}")
    public ResponseEntity<CaseDetails> getCaseById(
            @PathVariable Long id) {

        return caseService.getCaseById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<CaseDetails> saveCase(
            @RequestBody CaseDetails caseDetails) {

        CaseDetails savedCase =
                caseService.saveCase(caseDetails);

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(savedCase);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteCase(
            @PathVariable Long id) {

        caseService.deleteCase(id);

        return ResponseEntity.noContent().build();
    }
}