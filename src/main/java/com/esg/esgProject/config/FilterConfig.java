package com.esg.esgProject.config;

import com.esg.esgProject.auth.FirebaseAuthenticationFilter;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.web.servlet.FilterRegistrationBean;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.core.annotation.Order;
import org.springframework.web.cors.CorsConfiguration;
import org.springframework.web.cors.UrlBasedCorsConfigurationSource;
import org.springframework.web.filter.CorsFilter;


@Configuration
public class FilterConfig {

    private final FirebaseAuthenticationFilter firebaseAuthenticationFilter;

    public FilterConfig(FirebaseAuthenticationFilter firebaseAuthenticationFilter){
        this.firebaseAuthenticationFilter = firebaseAuthenticationFilter;
    }

    @Bean
    @Order(1) // CORS 필터를 먼저 실행
    public FilterRegistrationBean<CorsFilter> corsFilter(){
        CorsConfiguration corsConfiguration = new CorsConfiguration();
        corsConfiguration.addAllowedOrigin("http://localhost:8070");
        corsConfiguration.addAllowedHeader("*");
        corsConfiguration.addAllowedMethod("*");
        corsConfiguration.setAllowCredentials(true);

        UrlBasedCorsConfigurationSource source = new UrlBasedCorsConfigurationSource();
        source.registerCorsConfiguration("/**", corsConfiguration);

        return new FilterRegistrationBean<>(new CorsFilter(source));
    }

    @Bean
    @Order(2) // CORS 필터 이후 Firebase 인증필터를 실행
    public FilterRegistrationBean<FirebaseAuthenticationFilter> firebaseAuthFilter() {
        FilterRegistrationBean<FirebaseAuthenticationFilter> registrationBean = new FilterRegistrationBean<>();
        registrationBean.setFilter(firebaseAuthenticationFilter)  ;
        registrationBean.addUrlPatterns("/*"); // 모든 URL 패턴에 필터 적용
        return registrationBean;
    }
}
