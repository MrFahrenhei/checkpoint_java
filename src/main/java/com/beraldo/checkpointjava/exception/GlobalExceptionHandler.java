package com.beraldo.checkpointjava.exception;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.context.MessageSourceResolvable;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.web.ErrorResponse;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.method.annotation.HandlerMethodValidationException;
import org.springframework.web.method.annotation.MethodArgumentTypeMismatchException;

import java.util.List;

@RestControllerAdvice
public class GlobalExceptionHandler  {

    private static final Logger log = LoggerFactory.getLogger(GlobalExceptionHandler.class);

    // catch my exceptions
    @ExceptionHandler(ApiException.class)
    public ResponseEntity<ResponseError> handleApi(ApiException ex){
        return ResponseEntity.status(ex.getStatus()).body(ResponseError.of(ex.getStatus(), ex.getMessage()));
    }

    // Catch everything else
    @ExceptionHandler(Exception.class)
    public ResponseEntity<ResponseError> handleUnexpected(Exception ex){
        if(ex instanceof ErrorResponse errorResponse){
            HttpStatusCode status = errorResponse.getStatusCode();
            return ResponseEntity.status(status).body(ResponseError.of(status, errorResponse.getBody().getDetail()));
        }
        log.error("Unexpected error", ex);
        return ResponseEntity.internalServerError().body(ResponseError.of(HttpStatus.INTERNAL_SERVER_ERROR, "Internal Server Error"));
    }

    // @Positive on the path variable, get my message
    @ExceptionHandler(HandlerMethodValidationException.class)
    public ResponseEntity<ResponseError> handleParamValidation(HandlerMethodValidationException ex) {
        List<String> errors = ex.getAllErrors().stream() .map(MessageSourceResolvable::getDefaultMessage) .toList();
        return ResponseEntity.badRequest() .body(ResponseError.of(HttpStatus.BAD_REQUEST, "Invalid parameters", errors));
    }

    // catch the type
    @ExceptionHandler(MethodArgumentTypeMismatchException.class)
    public ResponseEntity<ResponseError> handleTypeMismatch(MethodArgumentTypeMismatchException ex) {
        String type = ex.getRequiredType() != null ? ex.getRequiredType().getSimpleName() : "value";
        return ResponseEntity.badRequest() .body(ResponseError.of(HttpStatus.BAD_REQUEST, "'" + ex.getName() + "' must be a valid " + type));
    }

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<ResponseError> handleBodyValidation(MethodArgumentNotValidException ex) {
        List<String> errors = ex.getBindingResult().getFieldErrors().stream() .map(e -> e.getField() + ": " + e.getDefaultMessage()) .toList();
        return ResponseEntity.badRequest().body(ResponseError.of(HttpStatus.BAD_REQUEST, "Invalid request body", errors));
    }

}
