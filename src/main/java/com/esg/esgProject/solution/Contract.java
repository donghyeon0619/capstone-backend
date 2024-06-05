package com.esg.esgProject.solution;

import lombok.Data;

import com.esg.esgProject.company.Company;

@Data
public class Contract {

    private Long contractId;
    private Long companyId;
    private boolean paidYn;

    private Company company;
}
