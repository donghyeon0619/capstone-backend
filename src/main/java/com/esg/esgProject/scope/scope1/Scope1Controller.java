package com.esg.esgProject.scope.scope1;

import com.esg.esgProject.common.ResponseObject;
import com.esg.esgProject.common.StatusCode;
import jakarta.servlet.http.HttpServletRequest;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/scope1")
public class Scope1Controller {

    private final Logger logger = LoggerFactory.getLogger(Scope1Controller.class);

    @Autowired
    private Scope1Service scope1Service;

    @GetMapping("/records")
    public ResponseObject<List<Scope1EmissionsDTO>> getEmissionsBySourceFuelYear(
            @RequestParam(value = "sourceType", required = false) String sourceType,
            HttpServletRequest request){

        ResponseObject<List<Scope1EmissionsDTO>> ret = new ResponseObject<>();
        String firebaseUid = (String)request.getAttribute("firebaseUserId");

        try {
            List<Scope1EmissionsDTO> scope1Records = scope1Service.getEmissionsBySourceFuelYear(firebaseUid, sourceType);
            ret.setReturnCode(StatusCode.OK);
            ret.setData(scope1Records);
        } catch (Exception e) {
            ret.setReturnCode(StatusCode.ERROR_SERVICE);
            ret.setData(null);
        }

        return ret;

    }



}
