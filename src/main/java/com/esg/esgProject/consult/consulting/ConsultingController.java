package com.esg.esgProject.consult.consulting;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.sql.SQLException;
import java.util.List;

@RestController
@RequestMapping("/api/consulting")
public class ConsultingController {

    @Autowired
    private ConsultingService consultingService;

    //Consulting 요청 생성
    @PostMapping("/create")
    public ResponseEntity<String> createConsulting(@RequestParam Long consultantId, @RequestBody Consulting consulting) throws SQLException {
        consultingService.createConsulting(consultantId, consulting);
        return ResponseEntity.ok("Consulting created successfully");
    }

    //Consultant ID별로 생성된 Consulting 요청 Get
    @GetMapping("/{consultantId}")
    public List<Consulting> getConsultingsByConsultantId(@PathVariable Long consultantId) {
        return consultingService.getConsultingsByConsultantId(consultantId);
    }
}