package com.esg.esgProject.consult.consultant;

import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

@Mapper
public interface ConsultantMapper {

    //Subject_name 기준
    List<Consultant> findConsultantBySubjectName(@Param("subjectName") String subjectName);

    //모든 컨설턴트
    List<Consultant> findAllConsultant();

    //consultant_id get
    Consultant getConsultantById(Long consultantId);

}
