package com.advocate.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.server.ResponseStatusException;

import com.advocate.entity.CaseDetails;
import com.advocate.service.CaseService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/cases")
public class CaseController {

	private final CaseService caseService;

	public CaseController(CaseService caseService) {
		this.caseService = caseService;
	}

	@GetMapping
	public ResponseEntity<List<CaseDetails>> getAllCases() {

		return ResponseEntity.ok(caseService.getAllCases());
	}

	@GetMapping("/{id}")
	public ResponseEntity<CaseDetails> getCaseById(@PathVariable Long id) {

		CaseDetails caseDetails = caseService.getCaseById(id);

		return ResponseEntity.ok(caseDetails);
	}

	@PostMapping
	public ResponseEntity<CaseDetails> saveCase(@Valid @RequestBody CaseDetails caseDetails) {

		CaseDetails savedCase = caseService.saveCase(caseDetails);

		return ResponseEntity.status(HttpStatus.CREATED).body(savedCase);
	}

	@PutMapping("/{id}")
	public ResponseEntity<CaseDetails> updateCase(@Valid @RequestBody CaseDetails caseDetails, @PathVariable Long id) {

		CaseDetails result = caseService.updateCase(id, caseDetails);

		return ResponseEntity.ok(result);

	}

	@DeleteMapping("/{id}")
	public ResponseEntity<Void> deleteCase(@PathVariable Long id) {

		caseService.deleteCase(id);

		return ResponseEntity.noContent().build();
	}
}