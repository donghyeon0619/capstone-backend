package com.esg.esgProject.user;

import lombok.*;

@Data
public class User {
   private Long userId;
   private Long companyId;
   private String firebaseUid;
   private String email;

}
