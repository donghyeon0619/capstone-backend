package com.esg.esgProject.solution;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class ContractService {

    private final ContractMapper contractMapper;
    //period 값 변환 후 새 리스트로 반환
    private final DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");

    public ContractService(ContractMapper contractMapper) {
        this.contractMapper = contractMapper;
    }

    //Paid, Unpaid
    public List<Contract> getContractsByPaidYn(boolean paidYn) {
        List<Contract> contracts = contractMapper.selectContractByPaidYn(paidYn);
        return contracts.stream().map(this::convertPeriodToLocalDateTime).collect(Collectors.toList());
    }

    private Contract convertPeriodToLocalDateTime(Contract contract) {
        if (contract.getCompany() != null && contract.getCompany().getPeriod() != null) {
            //String -> LocalDateTime 변환
            String periodString = contract.getCompany().getPeriod();
            LocalDateTime period = LocalDateTime.parse(periodString, formatter);

            //LocalDateTime -> String 변환
            contract.getCompany().setPeriod(period.toString());
        }
        return contract;
    }

}
