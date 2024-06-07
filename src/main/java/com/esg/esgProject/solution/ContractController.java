package com.esg.esgProject.solution;

import com.esg.esgProject.consult.consultant.Consultant;
import org.springframework.web.bind.annotation.*;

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
