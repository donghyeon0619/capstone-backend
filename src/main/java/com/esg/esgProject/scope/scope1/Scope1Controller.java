package com.esg.esgProject.scope.scope1;

import com.esg.esgProject.common.ResponseObject;
import com.esg.esgProject.common.StatusCode;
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

    @GetMapping("/category")
    public ResponseObject<List<Scope1>> getScope1ByCategoryId(@RequestParam(value = "categoryId") Long categoryId) {
        ResponseObject<List<Scope1>> ret = new ResponseObject<>();
        try {
            List<Scope1> scope1List = scope1Service.getScope1ByCategoryId(categoryId);
            ret.setReturnCode(StatusCode.OK);
            ret.setData(scope1List);
        } catch (Exception e) {
            logger.error("ERROR_SERVICE(getScope1ByCategoryIdError)", e);
            ret.setReturnCode(StatusCode.ERROR_SERVICE);
            ret.setData(null);
        }
        return ret;
    }

}
