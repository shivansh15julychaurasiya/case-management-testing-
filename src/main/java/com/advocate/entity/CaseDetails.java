package com.advocate.entity;




import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

@Entity
@Table(name = "case_details")
public class CaseDetails {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "Case number is required")
    @Size(max = 50, message = "Case number must not exceed 50 characters")
    private String caseNumber;

    @NotBlank(message = "Petitioner name is required")
    @Size(max = 100, message = "Petitioner name must not exceed 100 characters")
    private String petitioner;

    @NotBlank(message = "Status is required")
    private String status;

    public CaseDetails() {
    }

    public CaseDetails(
            Long id,
            String caseNumber,
            String petitioner,
            String status) {

        this.id = id;
        this.caseNumber = caseNumber;
        this.petitioner = petitioner;
        this.status = status;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getCaseNumber() {
        return caseNumber;
    }

    public void setCaseNumber(String caseNumber) {
        this.caseNumber = caseNumber;
    }

    public String getPetitioner() {
        return petitioner;
    }

    public void setPetitioner(String petitioner) {
        this.petitioner = petitioner;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }
}