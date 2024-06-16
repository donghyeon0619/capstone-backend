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

    //공장, 생산시설 분야(Production)/ 수송, 배송분야(Transport) / 임직원, 고객분야(Service)/ 건축, 건물(building), 에너지 효율(dispose)
    @GetMapping("/subjects")
    public List<Consultant> getConsultants(@RequestParam String subjectName) {
        return consultantService.getConsultantsBySubjectName(subjectName);
    }

    //모든 컨설턴트
    @GetMapping("/all")
    public List<Consultant> getAllConsultant() {
        return consultantService.getAllConsultant();
    }
}
