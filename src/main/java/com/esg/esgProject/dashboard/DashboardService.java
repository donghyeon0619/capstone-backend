package com.esg.esgProject.dashboard;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.List;

@Service
public class DashboardService {

    @Autowired
    private DashboardMapper dashboardMapper;

    // 배출 및 감축원
    public List<DashboardDTO> getDashboardData(Long companyId) {
        return dashboardMapper.getDashboardData(companyId);
    }

    //회사별 주요 배출원
    public List<Dashboard> getEmissionsByCompanyId(Long companyId) {
        return dashboardMapper.getEmissionsByCompanyId(companyId);
    }

    //회사별 주요 감축 솔루션
    public List<Dashboard> getReducesByCompanyId(Long companyId) {
        return dashboardMapper.getReducesByCompanyId(companyId);
    }

    // scope1 배출량 계산
    public BigDecimal calculateTotalScope1Emissions(Long companyId) {
        return dashboardMapper.calculateTotalScope1Emissions(companyId);
    }

    // scope2 배출량 계산
    public BigDecimal calculateTotalScope2Emissions(Long companyId) {
        return dashboardMapper.calculateTotalScope2Emissions(companyId);
    }

    // 총 배출량
    public BigDecimal calculateTotalEmissions(Long companyId) {
        BigDecimal totalScope1Emissions = calculateTotalScope1Emissions(companyId);
        BigDecimal totalScope2Emissions = calculateTotalScope2Emissions(companyId);
        return totalScope1Emissions.add(totalScope2Emissions);
    }

    // 연도별 scope1 배출량 조회
    public BigDecimal getScope1EmissionsByYear(Long companyId, int year) {
        return dashboardMapper.getScope1EmissionsByYear(companyId, year);
    }

    // 연도별 scope2 배출량 조회
    public BigDecimal getScope2EmissionsByYear(Long companyId, int year) {
        return dashboardMapper.getScope2EmissionsByYear(companyId, year);
    }

    // 연도별 scope1 감축량 계산
    public BigDecimal calculateScope1Reduction(Long companyId, int baselineYear, int currentYear) {
        BigDecimal baselineEmissions = getScope1EmissionsByYear(companyId, baselineYear);
        BigDecimal currentEmissions = getScope1EmissionsByYear(companyId, currentYear);
        return dashboardMapper.calculateScope1Reduction(baselineEmissions, currentEmissions);
    }

    // 연도별 scope2 감축량 계산
    public BigDecimal calculateScope2Reduction(Long companyId, int baselineYear, int currentYear) {
        BigDecimal baselineEmissions = getScope2EmissionsByYear(companyId, baselineYear);
        BigDecimal currentEmissions = getScope2EmissionsByYear(companyId, currentYear);
        return dashboardMapper.calculateScope2Reduction(baselineEmissions, currentEmissions);
    }

    // 연도별 총 감축량 계산
    public BigDecimal calculateTotalReduction(Long companyId, int baselineYear, int currentYear) {
        BigDecimal baselineScope1Emissions = getScope1EmissionsByYear(companyId, baselineYear);
        BigDecimal currentScope1Emissions = getScope1EmissionsByYear(companyId, currentYear);
        BigDecimal baselineScope2Emissions = getScope2EmissionsByYear(companyId, baselineYear);
        BigDecimal currentScope2Emissions = getScope2EmissionsByYear(companyId, currentYear);
        BigDecimal scope1Reduction = calculateScope1Reduction(companyId, baselineYear, currentYear);
        BigDecimal scope2Reduction = calculateScope2Reduction(companyId, baselineYear, currentYear);
        return scope1Reduction.add(scope2Reduction);
    }

    // 월별 배출량 조회
    public List<MonthlyEmissionsDTO> getMonthlyEmissions(Long companyId, int year) {
        return dashboardMapper.getMonthlyEmissions(companyId, year);
    }

}
