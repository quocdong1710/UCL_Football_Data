package com.DataFootball.exception;

import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import lombok.Getter;

@Getter

public enum ErrorCode {
    UNCATEGORIZED_EXCEPTION(9999, "Uncategorized error", HttpStatus.INTERNAL_SERVER_ERROR),
    TEAM_NOT_FOUND(1001, "Team not found", HttpStatus.NOT_FOUND),
    PLAYER_NOT_FOUND(1002, "Player not found", HttpStatus.NOT_FOUND),
    JSON_PARSE_ERROR(1003, "Error parsing JSON", HttpStatus.BAD_REQUEST),
    INTERNAL_SERVER_ERROR(1004, "Internal server error", HttpStatus.INTERNAL_SERVER_ERROR),
    INVALID_LEAGUE_CODE(1005, "Invalid league code", HttpStatus.BAD_REQUEST),
    API_RESPONSE_EMPTY(1006, "API response is empty", HttpStatus.BAD_REQUEST),
    ;

    ErrorCode(int code, String message, HttpStatusCode statusCode) {
        this.code = code;
        this.message = message;
        this.statusCode = statusCode;
    }

    private int code;
    private String message;
    private HttpStatusCode statusCode;
}
