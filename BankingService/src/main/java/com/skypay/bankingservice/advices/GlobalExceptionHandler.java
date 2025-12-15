package com.skypay.bankingservice.advices;

import com.skypay.bankingservice.exceptions.InsufficientBalanceException;
import com.skypay.bankingservice.exceptions.InvalidAmountException;
import jakarta.servlet.http.HttpServletRequest;
import lombok.NonNull;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.servlet.NoHandlerFoundException;

import java.util.List;

@RestControllerAdvice()
@Slf4j
public class GlobalExceptionHandler {

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<@NonNull ApiResponse<Object>> handleValidationExceptions(MethodArgumentNotValidException ex, HttpServletRequest request) {
        log.warn("a MethodArgumentNotValidException occurred");
        List<String> errors = ex.getBindingResult().getFieldErrors().stream()
                .map(fieldError -> fieldError.getField() + ": " + fieldError.getDefaultMessage())
                .toList();

        ApiError apiError = new ApiError("Validation Failed", "VALIDATION_ERROR", errors);
        ApiResponse<Object> response = ApiResponse.error(apiError);
        response.setPath(request.getRequestURI());
        return new ResponseEntity<>(response, HttpStatus.BAD_REQUEST);
    }

    @ExceptionHandler(NoHandlerFoundException.class)
    public ResponseEntity<@NonNull ApiResponse<Object>> handleNoHandlerFound(NoHandlerFoundException ex, HttpServletRequest request) {
        log.warn("Route not found: {} {}", ex.getHttpMethod(), ex.getRequestURL());
        ApiError apiError = new ApiError("The requested route does not exist.", "ROUTE_NOT_FOUND");
        ApiResponse<Object> response = ApiResponse.error(apiError);
        response.setPath(request.getRequestURI());
        return new ResponseEntity<>(response, HttpStatus.NOT_FOUND);
    }

    @ExceptionHandler(InsufficientBalanceException.class)
    public ResponseEntity<@NonNull ApiResponse<Object>> handleInsufficientBalanceException(InsufficientBalanceException ex, HttpServletRequest request) {
        log.warn("a InsufficientBalanceException occurred");
        ApiError apiError = new ApiError(ex.getMessage(), "INVALID_OPERATION");
        ApiResponse<Object> response = ApiResponse.error(apiError);
        response.setPath(request.getRequestURI());
        return new ResponseEntity<>(response, HttpStatus.BAD_REQUEST);
    }

    @ExceptionHandler(InvalidAmountException.class)
    public ResponseEntity<@NonNull ApiResponse<Object>> handleInvalidAmountException(InvalidAmountException ex, HttpServletRequest request) {
        log.warn("a InvalidAmountException occurred");
        ApiError apiError = new ApiError(ex.getMessage(), "BAD_REQUEST");
        ApiResponse<Object> response = ApiResponse.error(apiError);
        response.setPath(request.getRequestURI());
        return new ResponseEntity<>(response, HttpStatus.BAD_REQUEST);
    }

    @ExceptionHandler(HttpMessageNotReadableException.class)
    public ResponseEntity<@NonNull ApiResponse<Object>> handleJsonParseException(HttpMessageNotReadableException ex, HttpServletRequest request)
    {
        log.warn("An HttpMessageNotReadableException occurred: {}", ex.getMessage());
        ApiError apiError = new ApiError(ex.getMessage(), "BAD_REQUEST");
        ApiResponse<Object> response = ApiResponse.error(apiError);
        response.setPath(request.getRequestURI());
        return new ResponseEntity<>(response, HttpStatus.BAD_REQUEST);
    }

    @ExceptionHandler(Exception.class)
    public ResponseEntity<@NonNull ApiResponse<Object>> handleGlobalExceptions(Exception ex, HttpServletRequest request) {
        log.error("Unhandled exception occurred: {}", ex.getMessage(), ex);
        ApiError apiError = new ApiError("An unexpected internal server error occurred.", "INTERNAL_SERVER_ERROR");
        ApiResponse<Object> response = ApiResponse.error(apiError);
        response.setPath(request.getRequestURI());
        return new ResponseEntity<>(response, HttpStatus.INTERNAL_SERVER_ERROR);
    }



}

