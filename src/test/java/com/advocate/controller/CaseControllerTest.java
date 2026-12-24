
package com.advocate.controller;

import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;
import static org.springframework.test.web.servlet.result.MockMvcResultHandlers.print;

import java.util.Arrays;
import java.util.Optional;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.http.MediaType;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

import com.advocate.entity.CaseDetails;
import com.advocate.exception.CaseNotFoundException;
import com.advocate.service.CaseService;

@WebMvcTest(CaseController.class)
public class CaseControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockitoBean
    private CaseService caseService;

    // 1. GET ALL CASES
    @Test
    public void testGetAllCases() throws Exception {

        CaseDetails caseDetails = new CaseDetails(
                1L,
                "A123/2026",
                "Rahul Sharma",
                "Pending"
        );

        when(caseService.getAllCases())
                .thenReturn(Arrays.asList(caseDetails));

        mockMvc.perform(get("/api/cases"))
                .andDo(print())
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].caseNumber")
                        .value("A123/2026"))
                .andExpect(jsonPath("$[0].petitioner")
                        .value("Rahul Sharma"));

        verify(caseService, times(1)).getAllCases();
    }

    // 2. GET CASE BY ID
    @Test
    public void testGetCaseById() throws Exception {

        CaseDetails caseDetails = new CaseDetails(
                1L,
                "A123/2026",
                "Rahul Sharma",
                "Pending"
        );

        when(caseService.getCaseById(1L))
                .thenReturn(caseDetails);

        mockMvc.perform(get("/api/cases/1"))
                .andDo(print())
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.caseNumber")
                        .value("A123/2026"));

        verify(caseService, times(1)).getCaseById(1L);
    }

    // 3. CASE NOT FOUND

 
    @Test
    public void testGetCaseNotFound() throws Exception {

        when(caseService.getCaseById(99L))
                .thenThrow(new CaseNotFoundException(
                        "Case not found with ID: 99"
                ));

        mockMvc.perform(get("/api/cases/99"))
                .andDo(print())
                .andExpect(status().isNotFound())
                .andExpect(jsonPath("$.message")
                        .value("Case not found with ID: 99"));

        verify(caseService, times(1)).getCaseById(99L);
    }

    // 4. CREATE CASE
    @Test
    public void testCreateCase() throws Exception {

        CaseDetails savedCase = new CaseDetails(
                2L,
                "B456/2026",
                "Amit Kumar",
                "Pending"
        );

        when(caseService.saveCase(any(CaseDetails.class)))
                .thenReturn(savedCase);

        String json = "{"
                + "\"caseNumber\":\"B456/2026\","
                + "\"petitioner\":\"Amit Kumar\","
                + "\"status\":\"Pending\""
                + "}";

        mockMvc.perform(
                post("/api/cases")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(json)
        )
                .andDo(print())
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.id").value(2))
                .andExpect(jsonPath("$.caseNumber")
                        .value("B456/2026"));

        verify(caseService, times(1))
                .saveCase(any(CaseDetails.class));
    }

    // 5. DELETE CASE
    @Test
    public void testDeleteCase() throws Exception {

        doNothing().when(caseService).deleteCase(1L);

        mockMvc.perform(delete("/api/cases/1"))
                .andDo(print())
                .andExpect(status().isNoContent());

        verify(caseService, times(1)).deleteCase(1L);
    }
    
    
    
    @Test
    void testUpdateCase() throws Exception {

        CaseDetails updatedCase = new CaseDetails(
            1L,
            "A123/2026",
            "Rahul Sharma",
            "DISPOSED"
        );

        when(caseService.updateCase(eq(1L), any(CaseDetails.class)))
            .thenReturn(updatedCase);

        mockMvc.perform(put("/api/cases/1")
                .contentType(MediaType.APPLICATION_JSON)
                .content("""
                    {
                        "caseNumber": "A123/2026",
                        "petitioner": "Rahul Sharma",
                        "status": "DISPOSED"
                    }
                    """))
            .andExpect(status().isOk())
            .andExpect(jsonPath("$.id").value(1))
            .andExpect(jsonPath("$.status").value("DISPOSED"));
    }
    
    
    
    
    
    
}
