package com.example.ecommerce.common;

import jakarta.servlet.http.HttpServletRequest;
import org.springframework.http.*;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;
import java.time.Instant;

@RestControllerAdvice
public class ApiExceptionHandler {
 @ExceptionHandler(ResponseStatusException.class) ResponseEntity<ApiError> status(ResponseStatusException ex,HttpServletRequest request){HttpStatusCode status=ex.getStatusCode();return ResponseEntity.status(status).body(new ApiError(Instant.now(),status.value(),"Request error",ex.getReason(),request.getRequestURI()));}
 @ExceptionHandler(MethodArgumentNotValidException.class) ResponseEntity<ApiError> validation(MethodArgumentNotValidException ex,HttpServletRequest request){String message=ex.getBindingResult().getFieldErrors().stream().map(e->e.getField()+": "+e.getDefaultMessage()).findFirst().orElse("Invalid request");return ResponseEntity.badRequest().body(new ApiError(Instant.now(),400,"Validation error",message,request.getRequestURI()));}
 @ExceptionHandler(Exception.class) ResponseEntity<ApiError> generic(Exception ex,HttpServletRequest request){return ResponseEntity.internalServerError().body(new ApiError(Instant.now(),500,"Internal server error","The request could not be completed",request.getRequestURI()));}
}
