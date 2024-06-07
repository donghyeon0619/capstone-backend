package com.esg.esgProject.solution;

import org.springframework.stereotype.Service;

import java.util.List;


@Service
public class ContractService {

    private ContractMapper contractMapper;

    public ContractService(ContractMapper contractMapper) {
        this.contractMapper = contractMapper;
    }

    // Paid, Unpaid
    public List<Contract> getContractsByPaidYn(boolean paidYn) {
        return contractMapper.selectContractByPaidYn(paidYn);
    }


}

