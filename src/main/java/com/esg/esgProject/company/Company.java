package com.esg.esgProject.company;


import com.esg.esgProject.subject.Subject;
import lombok.Data;

import java.time.LocalDateTime;
import java.util.List;

@Data
public class Company {

    private Long companyId;
    private String companyName;
    private String managerName;
    private String managerPhone;
    private Integer exportYn;
    private Integer memberNum;
    private Integer netZeroPoint;
    //LocalDateTime 오류로 수정 -> String
    private String period;
    private String department;
    private String image;
    private List<Subject> subjects;

}
