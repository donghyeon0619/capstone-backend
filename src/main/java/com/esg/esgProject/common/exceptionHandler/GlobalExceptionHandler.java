package com.esg.esgProject.common.exceptionHandler;

import com.esg.esgProject.common.ResponseObject;
import com.esg.esgProject.common.StatusCode;
import lombok.extern.slf4j.Slf4j;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@Slf4j
@RestControllerAdvice
public class GlobalExceptionHandler {

    private final Logger logger = LoggerFactory.getLogger(GlobalExceptionHandler.class);

    @ExceptionHandler(IllegalArgumentException.class)
    public ResponseEntity<ResponseObject<String>> handleIllegalArgumentException(IllegalArgumentException ex){

        logger.error("IllegalArgumentException: ", ex); //  예외 로그에 기록

        ResponseObject<String> response = new ResponseObject<>();
        response.setReturnCode(StatusCode.BAD_REQUEST);
        response.setData("Invalid request parameters. Please check your input and try again.");
        return new ResponseEntity<>(response, HttpStatus.BAD_REQUEST);
    }

    @ExceptionHandler(Exception.class)
    public ResponseEntity<ResponseObject<String>> handleException(Exception ex){

        logger.error("Unexpected error occurred: ", ex); // 예외 로그에 기록

        ResponseObject<String> response = new ResponseObject<>();
        response.setReturnCode(StatusCode.INTERNAL_SERVER_ERROR);
        response.setData("An unexpected error occurred. Please try again later.");
        return new ResponseEntity<>(response, HttpStatus.INTERNAL_SERVER_ERROR);
    }

}
