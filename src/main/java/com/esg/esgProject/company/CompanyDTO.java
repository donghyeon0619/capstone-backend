package com.esg.esgProject.company;

import lombok.Data;

import java.util.List;

@Data
public class CompanyDTO {
    private String companyName;
    private String managerName;
    private String managerPhone;
    private String department;
    private Integer isExport;
    private List<String>  subjects;
}
