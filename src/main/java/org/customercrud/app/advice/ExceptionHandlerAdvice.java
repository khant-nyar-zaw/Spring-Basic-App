package org.customercrud.app.advice;

import org.customercrud.app.customer.ErrorDetail;
import org.customercrud.app.exceptions.CustomerNotFoundException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class ExceptionHandlerAdvice {

    @ExceptionHandler(CustomerNotFoundException.class)
    public ResponseEntity<ErrorDetail> noCustomerFoundHandler() {
        ErrorDetail error = new ErrorDetail();
        error.setMessage("No Customer Found");
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(error);
    }
}
