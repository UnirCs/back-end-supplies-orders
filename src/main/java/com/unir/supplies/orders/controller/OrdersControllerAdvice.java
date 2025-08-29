package com.unir.supplies.orders.controller;

import com.unir.supplies.orders.controller.model.ErrorResponse;
import com.unir.supplies.orders.exception.BadSupplyModificationException;
import com.unir.supplies.orders.exception.InternalErrorException;
import com.unir.supplies.orders.exception.SupplyNotFoundException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

@ControllerAdvice
public class OrdersControllerAdvice {

    @ExceptionHandler(SupplyNotFoundException.class)
    public ResponseEntity<ErrorResponse> handleSupplyNotFound(SupplyNotFoundException ex) {
         return ResponseEntity
                 .status(HttpStatus.NOT_FOUND)
                 .body(ErrorResponse.builder()
                         .details(ex.getMessage())
                         .build());
     }

    @ExceptionHandler(BadSupplyModificationException.class)
    public ResponseEntity<ErrorResponse> handleSupplyModification(SupplyNotFoundException ex) {
        return ResponseEntity
                .status(HttpStatus.BAD_REQUEST)
                .body(ErrorResponse.builder()
                        .details(ex.getMessage())
                        .build());
    }

    @ExceptionHandler(InternalErrorException.class)
    public ResponseEntity<ErrorResponse> handleGenericError(SupplyNotFoundException ex) {
        return ResponseEntity
                .status(HttpStatus.INTERNAL_SERVER_ERROR)
                .body(ErrorResponse.builder()
                        .details(ex.getMessage())
                        .build());
    }
}
