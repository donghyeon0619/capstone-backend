package com.esg.esgProject.scope.scope2;

import com.google.type.DateTime;
import lombok.Data;

@Data
public class Scope2 {
    private Long scope2Id;
    private Long companyId;
    private Long categoryId;
    private String source;
    private String tariff;
    private String contractedPower;
    private DateTime regDate;
    private double emissions;
}
