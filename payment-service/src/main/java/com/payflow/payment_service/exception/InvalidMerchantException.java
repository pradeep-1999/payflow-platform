package com.payflow.payment_service.exception;

public class InvalidMerchantException
        extends RuntimeException {

    public InvalidMerchantException(String message) {
        super(message);
    }

}