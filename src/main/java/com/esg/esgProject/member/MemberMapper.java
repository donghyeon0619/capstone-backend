package com.esg.esgProject.member;

import org.apache.ibatis.annotations.Mapper;

import java.sql.SQLException;
import java.util.List;

@Mapper
public interface MemberMapper {
    public List<Member> selectMember(Member member) throws SQLException;
    public void insertMember(Member member) throws SQLException;
}
