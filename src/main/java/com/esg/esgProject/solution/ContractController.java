package com.esg.esgProject.solution;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/solution")
public class ContractController {
    private final ContractService contractService;

    public ContractController(ContractService contractService) {
        this.contractService = contractService;
    }

    //paid, unpaid
    @GetMapping("/paid/{paidYn}")
    public List<Contract> getPaidContract(@PathVariable int paidYn) {
        boolean isPaid = (paidYn == 1);
        return contractService.getContractsByPaidYn(isPaid);
    }

}
