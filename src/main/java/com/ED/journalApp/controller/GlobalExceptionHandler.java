package com.ED.journalApp.controller;

import com.ED.journalApp.Error.CreationFailure;
import com.ED.journalApp.Error.ErrorResponse;
import com.ED.journalApp.Error.NotFound;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

import java.time.LocalDateTime;

@ControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(NotFound.class)
    public ResponseEntity<?> handleNotFoundException(NotFound notFound)
    {
        ErrorResponse errorResponse=new ErrorResponse(LocalDateTime.now(),notFound.getMessage(), HttpStatus.NOT_FOUND);
        return new ResponseEntity<>(errorResponse,HttpStatus.NOT_FOUND);
    }

    @ExceptionHandler(CreationFailure.class)
    public ResponseEntity<?> handleCreationFailureException(CreationFailure creationFailure)
    {
        ErrorResponse errorResponse=new ErrorResponse(LocalDateTime.now(),creationFailure.getMessage(),HttpStatus.BAD_REQUEST);
        return new ResponseEntity<>(errorResponse,HttpStatus.BAD_REQUEST);
    }

}
