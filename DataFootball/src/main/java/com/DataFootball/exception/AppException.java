package com.DataFootball.exception;

public class AppException extends RuntimeException {
    private static final long serialVersionUID = 1L;

    public AppException(ErrorCode errorCode) {
        super(errorCode.getMessage());
        this.errorCode = errorCode;
    }

    private final ErrorCode errorCode;

    public ErrorCode getErrorCode() {
        return errorCode;
    }

}
