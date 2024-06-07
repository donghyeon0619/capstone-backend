package com.esg.esgProject.scope.scope1;

import org.apache.ibatis.annotations.Mapper;

import java.util.List;

@Mapper
public interface Scope1Mapper {
    List<Scope1> findByCategoryId(Long categoryId);

}
