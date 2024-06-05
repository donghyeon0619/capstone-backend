package com.esg.esgProject.consult.consultant;

import com.esg.esgProject.company.Company;
import com.esg.esgProject.subject.Subject;
import lombok.Data;

@Data
public class Consultant {
    private Long consultantId;
    private Long companyId;
    private String reference;
    private Integer consultingRequest;

    private Company company;
    private Subject subject;
}
