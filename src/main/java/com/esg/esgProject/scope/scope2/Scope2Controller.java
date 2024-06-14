package com.esg.esgProject.scope.scope2;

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
@RequestMapping("/api/scope2")
public class Scope2Controller {
    private final Logger logger = LoggerFactory.getLogger(Scope2Controller.class);

    @Autowired
    private Scope2Service scope2Service;

    @GetMapping("/records")
    public ResponseObject<List<Scope2EmissionsDTO>> getEmissionsBySourceFuelYear(
            @RequestParam(value = "scope2Option", required = false) String scope2Option,
            HttpServletRequest request){

        ResponseObject<List<Scope2EmissionsDTO>> ret = new ResponseObject<>();
        String firebaseUid = (String)request.getAttribute("firebaseUserId");

        try {
            List<Scope2EmissionsDTO> scope2Records = scope2Service.getEmissionsBySourceFuelYear(firebaseUid, scope2Option);
            ret.setReturnCode(StatusCode.OK);
            ret.setData(scope2Records);
        } catch (Exception e) {
            ret.setReturnCode(StatusCode.ERROR_SERVICE);
            ret.setData(null);
        }

        return ret;

    }

}
