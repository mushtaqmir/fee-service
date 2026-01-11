package com.example.fee.exception;

import feign.FeignException;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(StudentServiceException.class)
    @ResponseStatus(HttpStatus.SERVICE_UNAVAILABLE)
    public Map<String, String> handleStudentServiceError(StudentServiceException ex) {
        return Map.of("error", ex.getMessage());
    }

    @ExceptionHandler(StudentNotFoundException.class)
    @ResponseStatus(HttpStatus.NOT_FOUND)
    public Map<String, String> handleStudentNotFound(StudentNotFoundException ex) {
        return Map.of(
            "error", ex.getMessage()
        );
    }

    // Optional safety net
//    @ExceptionHandler(FeignException.class)
//    @ResponseStatus(HttpStatus.BAD_GATEWAY)
//    public Map<String, String> handleFeignError(FeignException ex) {
//        return Map.of("error", "Downstream service error");
//    }
}
