package com.beraldo.checkpointjava.exception;

import org.springframework.http.HttpStatusCode;

import java.time.LocalDateTime;
import java.util.List;

public record ResponseError(int status, String message, List<String> errors, LocalDateTime time) {
    public static ResponseError of(HttpStatusCode status, String message){
        return new ResponseError(status.value(), message, List.of(), LocalDateTime.now());
    }
    public static ResponseError of(HttpStatusCode status, String message, List<String> errors){
        return new ResponseError(status.value(), message, errors, LocalDateTime.now());
    }
}
