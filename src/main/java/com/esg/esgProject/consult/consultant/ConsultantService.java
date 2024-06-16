package com.esg.esgProject.consult.consultant;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ConsultantService {
    @Autowired
    private ConsultantMapper consultantMapper;

    public List<Consultant> getConsultantsBySubjectName(String subjectName) {
        return consultantMapper.findConsultantBySubjectName(subjectName);
    }

    public List<Consultant> getAllConsultant() {
        return consultantMapper.findAllConsultant();
    }

}
