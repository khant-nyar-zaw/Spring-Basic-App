package org.customercrud.app.advice;

import org.customercrud.app.customer.ErrorDetail;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.servlet.NoHandlerFoundException;

@RestControllerAdvice
public class NoHandlerFoundAdvice {
    @ExceptionHandler(NoHandlerFoundException.class)
    public ResponseEntity<ErrorDetail> noCustomerFoundHandler(){
        ErrorDetail error= new ErrorDetail();
        error.setMessage("Content Not Found");
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(error);
    }
}
