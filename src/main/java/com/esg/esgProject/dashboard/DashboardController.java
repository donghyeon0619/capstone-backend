package com.esg.esgProject.dashboard;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;


import java.math.BigDecimal;
import java.util.List;

@RestController
@RequestMapping("/api/dashboard")
public class DashboardController {

    @Autowired
    private DashboardService dashboardService;


    // 배출 및 감축원
    @GetMapping
    public List<DashboardDTO> getDashboardData(@RequestParam Long companyId) {
        return dashboardService.getDashboardData(companyId);
    }

    //회사별 주요 배출원
    @GetMapping("/getemissions/{companyId}")
    public List<Dashboard> getEmissionsByCompanyId(@PathVariable Long companyId) {
        return dashboardService.getEmissionsByCompanyId(companyId);
    }

    //회사별 주요 감축원
    @GetMapping("/getreduces/{companyId}")
    public List<Dashboard> getReducesByCompanyId(@PathVariable Long companyId) {
        return dashboardService.getReducesByCompanyId(companyId);
    }

    // 총 배출량
    @GetMapping("/calculateTotal/{companyId}")
    public ResponseEntity<BigDecimal> calculateTotal(@PathVariable Long companyId) {
        BigDecimal totalEmissions = dashboardService.calculateTotalEmissions(companyId);
        return ResponseEntity.ok(totalEmissions);
    }

    // scope1 배출량
    @GetMapping("/calculateTotalScope1/{companyId}")
    public ResponseEntity<BigDecimal> calculateTotalScope1Emissions(@PathVariable Long companyId) {
        BigDecimal totalScope1Emissions = dashboardService.calculateTotalScope1Emissions(companyId);
        return ResponseEntity.ok(totalScope1Emissions);
    }

    // scope2 배출량
    @GetMapping("/calculateTotalScope2/{companyId}")
    public ResponseEntity<BigDecimal> calculateTotalScope2Emissions(@PathVariable Long companyId) {
        BigDecimal totalScope2Emissions = dashboardService.calculateTotalScope2Emissions(companyId);
        return ResponseEntity.ok(totalScope2Emissions);
    }

    // 총 감축량
    @GetMapping("/calculateTotalReduction/{companyId}/{baselineYear}/{currentYear}")
    public ResponseEntity<BigDecimal> calculateTotalReduction(@PathVariable Long companyId,
                                                              @PathVariable int baselineYear,
                                                              @PathVariable int currentYear) {
        BigDecimal reduction = dashboardService.calculateTotalReduction(companyId, baselineYear, currentYear);
        return ResponseEntity.ok(reduction);
    }

    // scope1 감축량
    @GetMapping("/calculateScope1Reduction/{companyId}/{baselineYear}/{currentYear}")
    public ResponseEntity<BigDecimal> calculateScope1Reduction(@PathVariable Long companyId,
                                                               @PathVariable int baselineYear,
                                                               @PathVariable int currentYear) {
        BigDecimal reduction = dashboardService.calculateScope1Reduction(companyId, baselineYear, currentYear);
        return ResponseEntity.ok(reduction);
    }

    // scope2 감축량
    @GetMapping("/calculateScope2Reduction/{companyId}/{baselineYear}/{currentYear}")
    public ResponseEntity<BigDecimal> calculateScope2Reduction(@PathVariable Long companyId,
                                                               @PathVariable int baselineYear,
                                                               @PathVariable int currentYear) {
        BigDecimal reduction = dashboardService.calculateScope2Reduction(companyId, baselineYear, currentYear);
        return ResponseEntity.ok(reduction);
    }



    // 월별 배출량
    @GetMapping("/monthlyEmissions/{companyId}/{year}")
    public ResponseEntity<List<MonthlyEmissionsDTO>> getMonthlyEmissions(@PathVariable Long companyId, @PathVariable int year) {
        List<MonthlyEmissionsDTO> monthlyEmissions = dashboardService.getMonthlyEmissions(companyId, year);
        return ResponseEntity.ok(monthlyEmissions);
    }

}
