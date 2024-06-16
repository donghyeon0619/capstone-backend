package com.esg.esgProject.auth;

import com.esg.esgProject.common.ResponseObject;
import com.esg.esgProject.common.StatusCode;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.auth.FirebaseToken;
import jakarta.servlet.*;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

import java.io.IOException;

@Component
@RequiredArgsConstructor
    public class FirebaseAuthenticationFilter implements Filter {

    private final ObjectMapper objectMapper;
    private static final Logger logger = LoggerFactory.getLogger(FirebaseAuthenticationFilter.class);

    @Override
    public void init(FilterConfig filterConfig) throws ServletException {}

    @Override
    public void doFilter(ServletRequest request, ServletResponse response, FilterChain chain) throws IOException, ServletException {
        HttpServletRequest httpRequest = (HttpServletRequest) request;
        HttpServletResponse httpResponse = (HttpServletResponse) response;

        String token = httpRequest.getHeader("Authorization");
        if (token != null && token.startsWith("Bearer ")) {
            token = token.substring(7); // "Bearer " 접두사 제거
            logger.info("Received Firebase ID token: {}", token);
            try {
                logger.info("Validating Firebase ID...");
                FirebaseToken decodedToken = FirebaseAuth.getInstance().verifyIdToken(token);
                logger.info("dwqdwqdwq");
                httpRequest.setAttribute("firebaseUserId", decodedToken.getUid());
                httpRequest.setAttribute("firebaseUserEmail", decodedToken.getEmail());
                chain.doFilter(request, response);
            } catch (Exception e) {
                logger.error("Firebase token verification failed: {}", e.getMessage());
                writeErrorResponse(httpResponse, StatusCode.UNAUTHORIZED, "Invalid ID token");
            }
        } else {
            writeErrorResponse(httpResponse, StatusCode.UNAUTHORIZED, "Authorization header missing or invalid");
        }
    }

    private void writeErrorResponse(HttpServletResponse httpResponse, String statusCode, String message) throws IOException {
        ResponseObject<String> ret = new ResponseObject<>();
        ret.setReturnCode(statusCode);
        ret.setData(message);

        httpResponse.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
        httpResponse.setContentType("application/json");
        httpResponse.getWriter().write(objectMapper.writeValueAsString(ret));
    }

    @Override
    public void destroy() {
    }
}
