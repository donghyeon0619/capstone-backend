package com.esg.esgProject.test;

import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class TestController {
    @RequestMapping("/test")
    @CrossOrigin(origins = "http://localhost:8070") // 임시로 추가
    public String testCors() {
        return "CORS test successful";
    }

}
