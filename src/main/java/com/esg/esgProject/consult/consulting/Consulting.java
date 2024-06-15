package com.esg.esgProject.consult.consulting;

import com.esg.esgProject.company.Company;
import com.esg.esgProject.consult.consultant.Consultant;
import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Data;
import org.springframework.format.annotation.DateTimeFormat;

import java.time.LocalTime;
import java.util.Date;

@Data
public class Consulting {
    private Long consultingID;
    private Long consultantId;

    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd")
    private Date consultDate;

    private String  time1Start;
    private String  time1End;
    private String  time2Start;
    private String  time2End;

    private Byte consultType;

    private Company company;
}
