package com.esg.esgProject.user;

import org.apache.ibatis.annotations.Mapper;

import java.sql.SQLException;

@Mapper
public interface UserMapper {
    void insertUser(User user) throws SQLException;
    User findByFirebaseUid(String firebaseUid) throws SQLException;

    Long findCompanyIdByFirebaseUid(String firebaseUid) throws SQLException;
}
