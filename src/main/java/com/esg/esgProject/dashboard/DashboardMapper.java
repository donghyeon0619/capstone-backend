package com.esg.esgProject.dashboard;

import com.esg.esgProject.scope.scope1.Scope1;
import com.esg.esgProject.scope.scope2.Scope2;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;

import java.math.BigDecimal;
import java.util.List;

@Mapper
public interface DashboardMapper {

    // 배출 및 감축원
    List<DashboardDTO> getDashboardData(@Param("companyId") Long companyId);

    //회사별 주요 배출원
    List<Dashboard> getEmissionsByCompanyId(@Param("companyId") Long companyId);

    //회사별 주요 감축 솔루션
    List<Dashboard> getReducesByCompanyId(@Param("companyId") Long companyId);

    // 회사별 scope1
    List<Scope1> findScope1ByCompanyId(@Param("companyId") Long companyId);

    // 회사별 scope2
    List<Scope2> findScope2ByCompanyId(@Param("companyId") Long companyId);

    // scope1 배출량 계산
    BigDecimal calculateTotalScope1Emissions(@Param("companyId") Long companyId);

    // socpe2 배출량 계산
    BigDecimal calculateTotalScope2Emissions(@Param("companyId") Long companyId);

    // scope1 감축량 계산
    BigDecimal calculateScope1Reduction(@Param("baselineEmissions") BigDecimal baselineEmissions, @Param("currentEmissions") BigDecimal currentEmissions);

    // scope2 감축량 계산
    BigDecimal calculateScope2Reduction(@Param("baselineEmissions") BigDecimal baselineEmissions, @Param("currentEmissions") BigDecimal currentEmissions);

    // 연도별 scope1 배출량 조회
    BigDecimal getScope1EmissionsByYear(@Param("companyId") Long companyId, @Param("year") int year);

    // 연도별 scope2 배출량 조회
    BigDecimal getScope2EmissionsByYear(@Param("companyId") Long companyId, @Param("year") int year);

    //월별 배출량
    List<MonthlyEmissionsDTO> getMonthlyEmissions(@Param("companyId") Long companyId, @Param("year") int year);

}