package com.esg.esgProject.scope.scope1;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class Scope1Service {

    @Autowired
    private Scope1Mapper scope1Mapper;

    public List<Scope1> getScope1ByCategoryId(Long categoryId){
        return scope1Mapper.findByCategoryId(categoryId);
    }
}
