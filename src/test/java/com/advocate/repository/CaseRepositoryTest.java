package com.advocate.repository;





import static org.junit.jupiter.api.Assertions.*;

import java.util.List;
import java.util.Optional;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.data.jpa.test.autoconfigure.DataJpaTest;
import org.springframework.boot.jdbc.test.autoconfigure.AutoConfigureTestDatabase;
import org.springframework.test.context.ActiveProfiles;

import com.advocate.entity.CaseDetails;

@DataJpaTest
@AutoConfigureTestDatabase(
    replace = AutoConfigureTestDatabase.Replace.NONE
)
@ActiveProfiles("test")
public class CaseRepositoryTest {

    @Autowired
    private CaseRepository caseRepository;

    @Test
    void testSaveCase() {

        CaseDetails caseDetails = new CaseDetails(
            null,
            "A123/2026",
            "Rahul Sharma",
            "Pending"
        );

        CaseDetails savedCase = caseRepository.save(caseDetails);

        assertNotNull(savedCase.getId());

        assertEquals(
            "A123/2026",
            savedCase.getCaseNumber()
        );

        assertEquals(
            "Rahul Sharma",
            savedCase.getPetitioner()
        );
    }

    @Test
    void testFindCaseById() {

        CaseDetails caseDetails = new CaseDetails(
            null,
            "A123/2026",
            "Rahul Sharma",
            "Pending"
        );

        CaseDetails savedCase = caseRepository.save(caseDetails);

        Optional<CaseDetails> result =
            caseRepository.findById(savedCase.getId());

        assertTrue(result.isPresent());

        assertEquals(
            "A123/2026",
            result.get().getCaseNumber()
        );
    }

    @Test
    void testFindAllCases() {

        CaseDetails case1 = new CaseDetails(
            null, "A123/2026", "Rahul Sharma", "Pending"
        );

        CaseDetails case2 = new CaseDetails(
            null, "B456/2026", "Amit Kumar", "Disposed"
        );

        caseRepository.save(case1);
        caseRepository.save(case2);

        List<CaseDetails> result = caseRepository.findAll();

        assertEquals(2, result.size());
    }

    @Test
    void testDeleteCase() {

        CaseDetails caseDetails = new CaseDetails(
            null, "A123/2026", "Rahul Sharma", "Pending"
        );

        CaseDetails savedCase = caseRepository.save(caseDetails);

        Long id = savedCase.getId();

        caseRepository.deleteById(id);

        Optional<CaseDetails> result =
            caseRepository.findById(id);

        assertFalse(result.isPresent());
    }

    @Test
    void testExistsById() {

        CaseDetails caseDetails = new CaseDetails(
            null, "A123/2026", "Rahul Sharma", "Pending"
        );

        CaseDetails savedCase = caseRepository.save(caseDetails);

        boolean exists =
            caseRepository.existsById(savedCase.getId());

        assertTrue(exists);
    }
    

@Test
void testUpdateCase() {

    // 1. Create a new case
    CaseDetails caseDetails = new CaseDetails(
        null,
        "A123/2026",
        "Rahul Sharma",
        "Pending"
    );

    // 2. Save the case
    CaseDetails savedCase = caseRepository.save(caseDetails);

    // 3. Get the generated ID
    Long id = savedCase.getId();

    // 4. Fetch the existing case
    CaseDetails existingCase = caseRepository.findById(id)
        .orElseThrow();

    // 5. Update its status
    existingCase.setStatus("Disposed");

    // 6. Save the updated case
    CaseDetails updatedCase = caseRepository.save(existingCase);

    // 7. Fetch again from database
    CaseDetails result = caseRepository.findById(id)
        .orElseThrow();

    // 8. Verify updated data
    assertEquals("Disposed", result.getStatus());
    assertEquals(id, updatedCase.getId());
}

}
