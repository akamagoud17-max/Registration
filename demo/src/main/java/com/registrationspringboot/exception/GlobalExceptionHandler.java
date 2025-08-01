package com.registrationspringboot.exception;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.context.request.WebRequest;
import payload.ErrorDto;

import java.util.Date;

@ControllerAdvice
public class GlobalExceptionHandler {

//    @ExceptionHandler(ResourceNotFoundException.class)
//    public ResponseEntity<String> handleSpecificException(ResourceNotFoundException e){
//        return
//        new ResponseEntity<>(e.getMessage(), HttpStatus.INTERNAL_SERVER_ERROR);
//    }

    @ExceptionHandler(ResourceNotFoundException.class)
    public ResponseEntity<ErrorDto> handleSpecificException(ResourceNotFoundException e, WebRequest request){
        ErrorDto error=new ErrorDto(e.getMessage(),new Date(),request.getDescription(true));
        return
                new ResponseEntity<>(error, HttpStatus.INTERNAL_SERVER_ERROR);
    }

}
