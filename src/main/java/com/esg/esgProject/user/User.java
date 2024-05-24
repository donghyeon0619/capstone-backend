package com.esg.esgProject.user;

import lombok.*;

import java.util.Date;

@Data
public class User {
   private Long userId;
   private Long companyId;
   private String firebaseUid;
   private String email;

}
