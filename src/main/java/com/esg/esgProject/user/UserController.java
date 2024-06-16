package com.esg.esgProject.user;


import com.esg.esgProject.common.ResponseObject;
import com.esg.esgProject.common.StatusCode;
import com.esg.esgProject.company.Company;
import com.esg.esgProject.company.CompanyDTO;
import com.esg.esgProject.subject.Subject;
import jakarta.servlet.http.HttpServletRequest;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.sql.SQLException;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/api/user")
@CrossOrigin(origins = "http://localhost:8070")
public class UserController {

    private final Logger logger= LoggerFactory.getLogger(UserController.class);

    @Autowired
    private UserService userService;

    @PostMapping("/signUp")
    public ResponseObject<String> signUpUser(
            @RequestBody CompanyDTO companyDTO,
            HttpServletRequest request) throws Throwable{

        ResponseObject<String> ret = new ResponseObject<>();
        String firebaseUid = (String)request.getAttribute("firebaseUserId");
        String email = (String) request.getAttribute("firebaseUserEmail");

        //  사용자 정보 저장
        User user = new User();
        if(firebaseUid != null) user.setFirebaseUid(firebaseUid);
        if(email != null) user.setEmail(email);

        // 회사 정보 저장
        Company company = new Company();
        if (companyDTO != null) {
            company.setCompanyName(companyDTO.getCompanyName());
            company.setManagerName(companyDTO.getManagerName());
            company.setManagerPhone(companyDTO.getManagerPhone());
            company.setDepartment(companyDTO.getDepartment());
            company.setExportYn(companyDTO.getIsExport());
        }

        //  사업 분야 정보 저장
        List<Subject> subjectList = new ArrayList<>();
        if (companyDTO != null && companyDTO.getSubjects() != null) {
            for (String subjectName : companyDTO.getSubjects()) {
                Subject subject = new Subject();
                subject.setSubjectName(subjectName);
                subjectList.add(subject);
            }
        }

        try {
            userService.registerUserAndCompany(user, company, subjectList);
            ret.setReturnCode(StatusCode.OK);
            ret.setData("회원 가입 완료");
        } catch (Exception e){
            logger.error("ERROR_SERVICE(registerError)", e);
            ret.setReturnCode(StatusCode.ERROR_SERVICE);
            ret.setData("회원 가입 실패");
        }


        logger.info("ResponseObject: {}", ret); // 응답 데이터를 로그로 출력
        return ret;
    }

    @GetMapping("/companyId")
    public ResponseEntity<?> getCompanyIdByUid(@RequestParam("uid") String firebaseUid) {
        try {
            Long companyId = userService.getCompanyIdByFirebaseUid(firebaseUid);
            if (companyId != null) {
                return ResponseEntity.ok(companyId);
            } else {
                return ResponseEntity.notFound().build();
            }
        } catch (SQLException e) {
            return ResponseEntity.internalServerError().body("Database error: " + e.getMessage());
        } catch (Exception e) {
            return ResponseEntity.internalServerError().body("Internal server error: " + e.getMessage());
        }
    }

}
