package com.esg.esgProject.consult.consulting;

import com.esg.esgProject.consult.consultant.Consultant;
import com.esg.esgProject.consult.consultant.ConsultantMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.sql.SQLException;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
public class ConsultingService {

    @Autowired
    private ConsultingMapper consultingMapper;

    @Autowired
    private ConsultantMapper consultantMapper;

    public void createConsulting(Long consultantId, Consulting consulting) throws SQLException {

        //Stirng -> LocalTime 변환
        DateTimeFormatter timeFormatter = DateTimeFormatter.ofPattern("HH:mm");

        LocalTime time1Start = LocalTime.parse(consulting.getTime1Start(), timeFormatter);
        LocalTime time1End = LocalTime.parse(consulting.getTime1End(), timeFormatter);
        LocalTime time2Start = LocalTime.parse(consulting.getTime2Start(), timeFormatter);
        LocalTime time2End = LocalTime.parse(consulting.getTime2End(), timeFormatter);

        //LocalTime -> String 변환(DB 저장용)
        consulting.setTime1Start(time1Start.toString());
        consulting.setTime1End(time1End.toString());
        consulting.setTime2Start(time2Start.toString());
        consulting.setTime2End(time2End.toString());

        consulting.setConsultantId(consultantId);
        consultingMapper.insertConsulting(consulting);
    }

    //ConsultantId별로 Consulting 요청 GET
    public List<Consulting> getConsultingsByConsultantId(Long consultantId) {
        return consultingMapper.getConsultingsByConsultantId(consultantId);
    }

    // CompanyId별로 Consulting 개수 GET
    public Map<Long, Integer> getConsultingCount(Long consultantId) {
        List<Map<String, Object>> result = consultingMapper.getConsultingCount(consultantId);
        Map<Long, Integer> countMap = new HashMap<>();
        for (Map<String, Object> entry : result) {
            Long companyId = Long.parseLong(entry.get("company_id").toString());
            Integer count = Integer.parseInt(entry.get("consulting_count").toString());
            countMap.put(companyId, count);
        }
        return countMap;
    }
}