package com.revision.product.dto;

import org.springframework.http.HttpStatus;

import java.time.LocalDateTime;

//we are making this because if we get any error wo we'll know from which API we are getting this and what is the error code
public class ExceptionResponseDTO {
    private String apiPath;
    private HttpStatus statusCode;
    private String errorMessage;
    private LocalDateTime errorTime;

    public ExceptionResponseDTO(String apiPath, HttpStatus statusCode, String errorMessage, LocalDateTime errorTime) {
        this.apiPath = apiPath;
        this.statusCode = statusCode;
        this.errorMessage = errorMessage;
        this.errorTime = errorTime;
    }
    ExceptionResponseDTO(){

    }

    public String getApiPath() {
        return apiPath;
    }

    public void setApiPath(String apiPath) {
        this.apiPath = apiPath;
    }

    public HttpStatus getStatusCode() {
        return statusCode;
    }

    public void setStatusCode(HttpStatus statusCode) {
        this.statusCode = statusCode;
    }

    public String getErrorMessage() {
        return errorMessage;
    }

    public void setErrorMessage(String errorMessage) {
        this.errorMessage = errorMessage;
    }

    public LocalDateTime getErrorTime() {
        return errorTime;
    }

    public void setErrorTime(LocalDateTime errorTime) {
        this.errorTime = errorTime;
    }
}
