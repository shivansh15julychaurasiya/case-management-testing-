
package com.advocate.integration;

import static org.junit.Assert.assertEquals;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.http.MediaType;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.transaction.annotation.Transactional;

import com.advocate.entity.CaseDetails;
import com.advocate.repository.CaseRepository;

@SpringBootTest
@AutoConfigureMockMvc
@ActiveProfiles("test")
@Transactional
public class CaseIntegrationTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private CaseRepository caseRepository;

    // 1. Test CREATE API
    @Test
    void testCreateCase() throws Exception {

        String json = "{"
                + "\"caseNumber\":\"INT001/2026\","
                + "\"petitioner\":\"Vijay Chaurasiya\","
                + "\"status\":\"Pending\""
                + "}";

        mockMvc.perform(post("/api/cases")
                .contentType(MediaType.APPLICATION_JSON)
                .content(json))
            .andExpect(status().isCreated())
            .andExpect(jsonPath("$.id").exists())
            .andExpect(jsonPath("$.caseNumber").value("INT001/2026"))
            .andExpect(jsonPath("$.petitioner").value("Vijay Chaurasiya"));
    }

    // 2. Test GET ALL CASES API
    @Test
    void testGetAllCases() throws Exception {

        CaseDetails caseDetails = new CaseDetails(
                null,
                "INT002/2026",
                "Rahul Sharma",
                "Pending"
        );

        caseRepository.saveAndFlush(caseDetails);

        mockMvc.perform(get("/api/cases"))
            .andExpect(status().isOk())
            .andExpect(jsonPath("$[?(@.caseNumber == 'INT002/2026')]").isNotEmpty());
    }

    // 3. Test GET CASE BY ID API
    @Test
    void testGetCaseById() throws Exception {

        CaseDetails caseDetails = new CaseDetails(
                null,
                "INT003/2026",
                "Amit Kumar",
                "Pending"
        );

        CaseDetails savedCase = caseRepository.saveAndFlush(caseDetails);

        mockMvc.perform(get("/api/cases/" + savedCase.getId()))
            .andExpect(status().isOk())
            .andExpect(jsonPath("$.id").value(savedCase.getId()))
            .andExpect(jsonPath("$.caseNumber").value("INT003/2026"));
    }

    // 4. Test CASE NOT FOUND API
    @Test
    void testGetCaseNotFound() throws Exception {

        mockMvc.perform(get("/api/cases/99999999"))
            .andExpect(status().isNotFound());
    }

    // 5. Test DELETE CASE API
    @Test
    void testDeleteCase() throws Exception {

        CaseDetails caseDetails = new CaseDetails(
                null,
                "INT004/2026",
                "Suresh Kumar",
                "Pending"
        );

        CaseDetails savedCase = caseRepository.saveAndFlush(caseDetails);

        mockMvc.perform(delete("/api/cases/" + savedCase.getId()))
            .andExpect(status().isNoContent());

        mockMvc.perform(get("/api/cases/" + savedCase.getId()))
            .andExpect(status().isNotFound());
    }
    
    

@Test
void testUpdateCaseIntegration() throws Exception {

    // 1. Insert an existing case into the database
    CaseDetails caseDetails = new CaseDetails(
        null,
        "A123/2026",
        "Rahul Sharma",
        "Pending"
    );

    CaseDetails savedCase = caseRepository.saveAndFlush(caseDetails);

    Long id = savedCase.getId();

    // 2. Call PUT API to update the case
    mockMvc.perform(put("/api/cases/" + id)
            .contentType(MediaType.APPLICATION_JSON)
            .content("""
                {
                    "caseNumber": "A123/2026",
                    "petitioner": "Rahul Sharma",
                    "status": "Disposed"
                }
                """))
        .andExpect(status().isOk())
        .andExpect(jsonPath("$.id").value(id))
        .andExpect(jsonPath("$.caseNumber").value("A123/2026"))
        .andExpect(jsonPath("$.petitioner").value("Rahul Sharma"))
        .andExpect(jsonPath("$.status").value("Disposed"));

    // 3. Verify updated case in database
    CaseDetails updatedCase = caseRepository.findById(id)
        .orElseThrow();

    assertEquals("Disposed", updatedCase.getStatus());
}

}
