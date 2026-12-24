
package com.advocate.service;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.doNothing;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.web.server.ResponseStatusException;

import com.advocate.entity.CaseDetails;
import com.advocate.exception.CaseNotFoundException;
import com.advocate.repository.CaseRepository;

@ExtendWith(MockitoExtension.class)
public class CaseServiceTest {

    @Mock
    private CaseRepository caseRepository;

    @InjectMocks
    private CaseService caseService;

    @Test
    void testGetAllCases() {

        List<CaseDetails> cases = Arrays.asList(
            new CaseDetails(1L, "A123/2026", "Rahul Sharma", "Pending")
        );

        when(caseRepository.findAll()).thenReturn(cases);

        List<CaseDetails> result = caseService.getAllCases();

        assertEquals(1, result.size());
        assertEquals("A123/2026", result.get(0).getCaseNumber());

        verify(caseRepository, times(1)).findAll();
    }


    @Test
    void getCaseById() {

        CaseDetails caseDetails = new CaseDetails(
                1L, "A123/2026", "Rahul Sharma", "Pending"
        );

        when(caseRepository.findById(1L))
                .thenReturn(Optional.of(caseDetails));

        CaseDetails result = caseService.getCaseById(1L);

        assertNotNull(result);
        assertEquals("Rahul Sharma", result.getPetitioner());
        assertEquals("A123/2026", result.getCaseNumber());
    }
    
    @Test
    void getCaseByIdNotFound() {

        when(caseRepository.findById(105L))
                .thenReturn(Optional.empty());

        CaseNotFoundException exception = assertThrows(
                CaseNotFoundException.class,
                () -> caseService.getCaseById(105L)
        );

        assertEquals(
                "Case not found with ID: 105",
                exception.getMessage()
        );
    }
    
    

    @Test
    void testSaveCase() {

        CaseDetails newCase = new CaseDetails(
            1L, "A/V0102", "Vijay Chaurasiya", "Disposed"
        );

        CaseDetails savedCase = new CaseDetails(
            1L, "A/V0102", "Vijay Chaurasiya", "Disposed"
        );

        when(caseRepository.save(newCase)).thenReturn(savedCase);

        CaseDetails result = caseService.saveCase(newCase);

        assertNotNull(result.getId());
        assertEquals("A/V0102", result.getCaseNumber());

        verify(caseRepository).save(newCase);
    }

    @Test
    void testDeleteCase() {

        doNothing().when(caseRepository).deleteById(123L);

        caseService.deleteCase(123L);

        verify(caseRepository, times(1)).deleteById(123L);
    }

    @Test
    void testUpdateCase() {

        CaseDetails existingCase = new CaseDetails(
            1L, "A123/2026", "Rahul Sharma", "PENDING"
        );

        CaseDetails updatedCase = new CaseDetails(
            1L, "A123/2026", "Rahul Sharma", "DISPOSED"
        );

        when(caseRepository.findById(1L))
            .thenReturn(Optional.of(existingCase));

        when(caseRepository.save(any(CaseDetails.class)))
            .thenAnswer(invocation -> invocation.getArgument(0));

        CaseDetails result = caseService.updateCase(1L, updatedCase);

        assertEquals("DISPOSED", result.getStatus());

        verify(caseRepository, times(1)).findById(1L);
        verify(caseRepository, times(1)).save(existingCase);
    }

    @Test
    void testUpdateCaseNotFound() {

        CaseDetails updatedCase = new CaseDetails(
            1L, "A123/2026", "Rahul Sharma", "DISPOSED"
        );

        when(caseRepository.findById(1L))
            .thenReturn(Optional.empty());

        ResponseStatusException exception = assertThrows(
            ResponseStatusException.class,
            () -> caseService.updateCase(1L, updatedCase)
        );

        assertEquals(404, exception.getStatusCode().value());

        verify(caseRepository, times(1)).findById(1L);
        verify(caseRepository, never()).save(any(CaseDetails.class));
    }
}
