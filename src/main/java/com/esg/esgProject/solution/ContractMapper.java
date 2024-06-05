package com.esg.esgProject.solution;

import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;

import java.util.List;

@Mapper
public interface ContractMapper {

    //paid, Unpaid
    List<Contract> selectContractByPaidYn(boolean paidYn);
}
