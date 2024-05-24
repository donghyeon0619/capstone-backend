package com.esg.esgProject.company;

import org.apache.ibatis.annotations.Mapper;

import java.sql.SQLException;

@Mapper
public interface CompanyMapper {
    void insertCompany(Company company) throws SQLException;
    Company findCompanyById(Long id) throws SQLException;

}
