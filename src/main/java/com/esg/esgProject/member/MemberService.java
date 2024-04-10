package com.esg.esgProject.member;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.sql.SQLException;
import java.util.List;

@Service
public class MemberService implements MemberMapper{

    @Autowired
    MemberMapper memberMapper;

    public List<Member> selectMember(Member member) throws SQLException{
            return memberMapper.selectMember(member);
    }
    public void insertMember(Member member) throws SQLException{
            memberMapper.insertMember(member);
    }

}
