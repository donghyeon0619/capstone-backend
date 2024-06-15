package com.esg.esgProject.dashboard;

import com.esg.esgProject.company.Company;
import com.esg.esgProject.scope.scope1.Scope1;
import com.esg.esgProject.scope.scope2.Scope2;
import lombok.Data;

import java.math.BigDecimal;
import java.sql.Timestamp;

@Data
public class Dashboard {
    private Long transactionId;
    private String description;
    private String type;
    private Timestamp creationAt;
    private BigDecimal amount;
    private String detailData;

    private Company company;
    private Scope1 scope1;
    private Scope2 scope2;

}
