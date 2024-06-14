package com.esg.esgProject.scope.scope2;

import org.apache.ibatis.annotations.Mapper;

import java.util.List;
import java.util.Map;

@Mapper
public interface Scope2Mapper {
    List<Scope2EmissionsDTO> findEmissoionsBySourceFuelYear(Map<String, Object> params);

}
