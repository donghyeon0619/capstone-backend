package com.esg.esgProject.scope.scope1;

import org.apache.ibatis.annotations.Mapper;

import java.util.List;
import java.util.Map;

@Mapper
public interface Scope1Mapper {
    List<Scope1> findByCategoryId(Long categoryId);

    List<Scope1EmissionsDTO> findEmissoionsBySourceFuelYear(Map<String, Object> params);


}
