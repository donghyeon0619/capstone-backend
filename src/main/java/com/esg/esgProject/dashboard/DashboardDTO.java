package com.esg.esgProject.dashboard;

import com.esg.esgProject.company.Company;
import com.esg.esgProject.scope.scope1.Scope1;
import com.esg.esgProject.scope.scope2.Scope2;
import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Data;

import java.math.BigDecimal;
import java.sql.Timestamp;

@Data
public class DashboardDTO {
    private Long transactionId;
    private String description;
    private String type;

    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd HH:mm:ss")
    private Timestamp creationAt;

    private BigDecimal amount;
    private String detailData;

    private Company company;
    private Scope1 scope1;
    private Scope2 scope2;
}
