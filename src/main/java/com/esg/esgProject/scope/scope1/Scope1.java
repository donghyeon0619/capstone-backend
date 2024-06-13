package com.esg.esgProject.scope.scope1;

import com.google.type.DateTime;
import lombok.Data;

@Data
public class Scope1 {
    private Long scope1Id;
    private Long companyId;
    private Long categoryId;
    private String source;
    private String fuel;
    private DateTime regDate;
    private double emissions;
}
