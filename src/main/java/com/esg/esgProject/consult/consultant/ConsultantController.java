package com.esg.esgProject.consult.consultant;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/consultant")
public class ConsultantController {

    @Autowired
    private ConsultantService consultantService;

    @GetMapping("/subjects")
    public List<Consultant> getConsultants(@RequestParam String subjectName) {
        return consultantService.getConsultantsBySubjectName(subjectName);
    }
}
