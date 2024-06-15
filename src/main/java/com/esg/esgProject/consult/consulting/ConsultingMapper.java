package com.esg.esgProject.consult.consulting;

import org.apache.ibatis.annotations.Mapper;

import java.sql.SQLException;
import java.util.List;
import java.util.Map;

@Mapper
public interface ConsultingMapper {

    //Consulting 요청 생성
    void insertConsulting(Consulting consulting) throws SQLException;

    //ConsultId별로 Consulting GET
    List<Consulting> getConsultingsByConsultantId(Long consultantId);

    //ConsultId별로 Consulting 개수 GET
    List<Map<String, Object>> getConsultingCount(Long consultantId);
}
