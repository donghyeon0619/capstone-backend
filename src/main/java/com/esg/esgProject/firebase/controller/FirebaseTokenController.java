package com.esg.esgProject.firebase.controller;

import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.auth.FirebaseAuthException;
import com.google.firebase.auth.FirebaseToken;
import org.springframework.web.bind.annotation.*;

@RestController
public class FirebaseTokenController {

    //Firebase ID 토큰을 이용하여 사용자를 인증하는 방법
    @PostMapping(value = "/verifyFirebaseToken")
    public String authenticateUser(@RequestHeader("Authorization") String authorizationHeader) {
        try {
            //header에서 Bearer token 추출
            String idToken = authorizationHeader.substring("Bearer ".length());
            // ID 토큰 검증 시도
            FirebaseToken decodedToken = FirebaseAuth.getInstance().verifyIdToken(idToken);
            // 사용자 UID 추출
            //return "Token 사용자 추출UID: " + decodedToken.getUid();

            // 사용자 email 추출
            return "Token 사용자 email: " + decodedToken.getEmail();

            // 오류 예외
        } catch (FirebaseAuthException e) {
            // Firebase 인증 과정에서 발생하는 예외 처리
            return "인증 오류: " + e.getMessage();
        } catch (IllegalArgumentException e) {
            // ID 토큰이 잘못된 경우
            return "잘못된 토큰: " + e.getMessage();
        } catch (Exception e) {
            // 그 외 예외 처리
            return "알 수 없는 오류 발생: " + e.getMessage();
        }

    }
}



