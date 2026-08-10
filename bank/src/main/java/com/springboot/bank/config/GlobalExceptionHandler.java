package com.springboot.bank.config;

import com.springboot.bank.dto.response.ErrorResponseDto;
import com.springboot.bank.exception.ResourceNotFoundException;
import org.springframework.http.ResponseEntity;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.validation.BindingResult;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.MissingPathVariableException;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@ControllerAdvice
public class GlobalExceptionHandler {
    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<Map<String, String>> handleMethodArgumentNotValidException(MethodArgumentNotValidException e) {
        BindingResult bindingResult = e.getBindingResult();
        List<FieldError> list = bindingResult.getFieldErrors();
        Map<String, String> map = new HashMap<>();
        list.forEach(err -> {
            map.put(err.getField(), err.getDefaultMessage());
        });
        return ResponseEntity
                .badRequest()
                .body(map);
    }

    @ExceptionHandler(MissingPathVariableException.class)
    public ResponseEntity<ErrorResponseDto> handleMissingPathVariableException(
            MissingPathVariableException e) {

        return ResponseEntity
                .badRequest()
                .body(new ErrorResponseDto(
                        e.getVariableName() + " is mandatory"
                ));
    }

    @ExceptionHandler(ResourceNotFoundException.class)
    public ResponseEntity<ErrorResponseDto> handleResourceNotFoundException(ResourceNotFoundException e) {
        return ResponseEntity
                .badRequest()
                .body(new ErrorResponseDto(e.getMessage()));
    }


}
