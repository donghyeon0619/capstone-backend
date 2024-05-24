package com.esg.esgProject.config;

import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.CorsRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

@Configuration
public class AppConfig implements WebMvcConfigurer {
    @Override
    public void addCorsMappings(CorsRegistry registry){
        registry.addMapping("/**")
                .allowedOriginPatterns("http://localhost:8070") // 클라언트 요청 허용
                .allowedMethods("GET", "POST", "PUT", "DELETE") // 필요한 HTTP 메서드 허용
                .allowedHeaders("*")                            // 모든 요청해더 허용
                .allowCredentials(true);                        // 쿠키/인증 정보를 포함한 요청 허용

    }

    @Bean
    public ObjectMapper objectMapper() {
        return new ObjectMapper();
    }
}
