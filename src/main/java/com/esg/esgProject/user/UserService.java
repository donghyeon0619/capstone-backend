package com.esg.esgProject.user;

import com.esg.esgProject.company.Company;
import com.esg.esgProject.company.CompanyMapper;
import com.esg.esgProject.subject.Subject;
import com.esg.esgProject.subject.SubjectMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.sql.SQLException;
import java.util.List;

@Service
public class UserService{

    @Autowired
    private UserMapper userMapper;

    @Autowired
    private CompanyMapper companyMapper;

    @Autowired
    private SubjectMapper subjectMapper;

    @Transactional
    public void registerUserAndCompany(User user, Company company, List<Subject> subjects) throws SQLException{
        //  회사 정보 저장
        companyMapper.insertCompany(company);



        //  회사 ID설정
        //  MyBatis에서 알아서 company객체에 알아서 CompanyId를 설정해줌
        Long companyId =company.getCompanyId();
        user.setCompanyId(companyId);

        for (Subject subject : subjects) {
            subject.setCompanyId(companyId);
            subjectMapper.insertSubject(subject);
        }


        //  사용자 정보 저장
        userMapper.insertUser(user);
    }

    public User findByFirebaseUid(String firebaseUid) throws SQLException{
        return userMapper.findByFirebaseUid(firebaseUid);
    };

    public Long getCompanyIdByFirebaseUid(String firebaseUid) throws SQLException{
        return userMapper.findCompanyIdByFirebaseUid(firebaseUid);
    }

}
