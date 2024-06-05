//package com.esg.esgProject.config;
//
//import com.esg.esgProject.auth.FirebaseAuthenticationFilter;
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.boot.web.servlet.FilterRegistrationBean;
//import org.springframework.context.annotation.Bean;
//import org.springframework.context.annotation.Configuration;
//
//@Configuration
//public class FilterConfig {
//
//    private final FirebaseAuthenticationFilter firebaseAuthenticationFilter;
//
//    public FilterConfig(FirebaseAuthenticationFilter firebaseAuthenticationFilter){
//        this.firebaseAuthenticationFilter = firebaseAuthenticationFilter;
//    }
//
//    @Bean
//    public FilterRegistrationBean<FirebaseAuthenticationFilter> firebaseAuthFilter() {
//        FilterRegistrationBean<FirebaseAuthenticationFilter> registrationBean = new FilterRegistrationBean<>();
//        registrationBean.setFilter(firebaseAuthenticationFilter)  ;
//        registrationBean.addUrlPatterns("/*"); // 모든 URL 패턴에 필터 적용
//        return registrationBean;
//    }
//}
