package com.esg.esgProject.scope.scope1;

import com.esg.esgProject.user.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.sql.SQLException;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
public class Scope1Service {

    @Autowired
    private Scope1Mapper scope1Mapper;

    @Autowired
    private UserService userService;

    public List<Scope1EmissionsDTO> getEmissionsBySourceFuelYear(String firebaseUid, String scope1Option) throws SQLException {
        Long companyId = userService.getCompanyIdByFirebaseUid(firebaseUid);
        Map<String, Object> params = new HashMap<>();
        params.put("companyId", companyId);
        params.put("scope1Option", scope1Option);
        return scope1Mapper.findEmissoionsBySourceFuelYear(params);
    }


    public List<Scope1> getScope1ByCategoryId(Long categoryId){
        return scope1Mapper.findByCategoryId(categoryId);
    }
}
