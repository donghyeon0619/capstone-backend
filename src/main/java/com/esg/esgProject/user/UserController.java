package com.esg.esgProject.user;


import com.esg.esgProject.common.ResponseObject;
import com.esg.esgProject.common.StatusCode;
import com.esg.esgProject.company.Company;
import com.esg.esgProject.subject.Subject;
import jakarta.servlet.http.HttpServletRequest;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/api/user")
public class UserController {

    private final Logger logger= LoggerFactory.getLogger(UserController.class);

    @Autowired
    private UserService userService;

    @PostMapping("/signUp")
    public ResponseObject<String> signUpUser(
            @RequestParam(value = "companyName") String companyName,
            @RequestParam(value = "managerName") String managerName,
            @RequestParam(value = "managerPhone") String managerPhone,
            @RequestParam(value = "department") String department,
            @RequestParam(value = "subjects") List<String> subjects,
            @RequestParam(value = "isExport") Integer isExport,
            HttpServletRequest request) throws Throwable{

        ResponseObject<String> ret = new ResponseObject<>();
        String firebaseUid = (String)request.getAttribute("firebaseUserId");
        String email = (String) request.getAttribute("email");

        //사용자 정보 저잦ㅇ
        User user = new User();
        user.setFirebaseUid(firebaseUid);
        user.setEmail(email);

        //회사 정보 저장
        Company company = new Company();
        company.setCompanyName(companyName);
        company.setManagerName(managerName);
        company.setManagerPhone(managerPhone);
        company.setDepartment(department);
        company.setExportYn(isExport);

        //사업 분야 정보 저장
        List<Subject> subjectList = new ArrayList<>();
        for (String subjectName : subjects) {
            Subject subject = new Subject();
            subject.setSubjectName(subjectName);
            subjectList.add(subject);
        }

        try {
            userService.registerUserAndCompany(user, company, subjectList);
            ret.setReturnCode(StatusCode.OK);
            ret.setData("회원 가입 완료");
        } catch (Exception e){
            ret.setReturnCode(StatusCode.ERROR_SERVICE);
            ret.setData("회원 가입 실패");
        }

       return ret;
    }

}
