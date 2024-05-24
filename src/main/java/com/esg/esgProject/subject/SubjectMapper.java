package com.esg.esgProject.subject;

import org.apache.ibatis.annotations.Mapper;

@Mapper
public interface SubjectMapper {
    void insertSubject(Subject subject);
}
