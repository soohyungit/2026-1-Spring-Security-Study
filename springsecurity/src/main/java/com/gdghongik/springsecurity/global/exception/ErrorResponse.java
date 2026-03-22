package com.gdghongik.springsecurity.global.exception;

import lombok.Builder;
import lombok.Getter;

//@Getter
//public class ErrorResponse {

//    private final String errorCodeName;

//    private final String errorMessage;

//    public ErrorResponse(ErrorCode errorCode) {
//        this.errorCodeName = errorCode.name();
//        this.errorMessage = errorCode.getErrorMessage();}}

@Builder
public record ErrorResponse(String errorCodeName, String errorMessage) {
    public static ErrorResponse from(ErrorCode errorCode){
        return ErrorResponse.builder()
                .errorCodeName(errorCode.getErrorMessage())
                .errorMessage(errorCode.getErrorMessage())
                .build();
    }
}