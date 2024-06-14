package com.esg.esgProject.scope.scope2;

import com.esg.esgProject.user.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.sql.SQLException;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
public class Scope2Service {

    @Autowired
    private Scope2Mapper scope2Mapper;

    @Autowired
    private UserService userService;

    public List<Scope2EmissionsDTO> getEmissionsBySourceFuelYear(String firebaseUid, String scope2Option) throws SQLException{
        Long companyId = userService.getCompanyIdByFirebaseUid(firebaseUid);
        Map<String, Object> params = new HashMap<>();
        params.put("companyId", companyId);
        params.put("scope2Option", scope2Option);
        return scope2Mapper.findEmissoionsBySourceFuelYear(params);

    }


}
