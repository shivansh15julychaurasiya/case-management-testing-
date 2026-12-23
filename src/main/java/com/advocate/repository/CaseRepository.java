package com.advocate.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.advocate.entity.CaseDetails;

public interface CaseRepository
        extends JpaRepository<CaseDetails, Long> {
}