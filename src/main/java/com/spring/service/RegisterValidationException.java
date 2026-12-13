
package com.spring.service;

import java.util.Map;

import lombok.Getter;

@Getter
public class RegisterValidationException extends RuntimeException {

    private final Map<String, String> errors;

    public RegisterValidationException(Map<String, String> errors) {
        super("Register validation failed.");
        this.errors = errors;
    }
}
