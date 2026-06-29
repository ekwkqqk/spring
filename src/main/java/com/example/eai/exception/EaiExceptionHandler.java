package com.example.eai.exception;

import com.example.eai.common.EaiResultCode;
import com.example.eai.dto.EaiRequestHeader;
import com.example.eai.dto.EaiResponse;
import com.example.eai.support.EaiResponseFactory;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.util.stream.Collectors;

@RestControllerAdvice
public class EaiExceptionHandler {

    private final EaiResponseFactory eaiResponseFactory;

    public EaiExceptionHandler(EaiResponseFactory eaiResponseFactory) {
        this.eaiResponseFactory = eaiResponseFactory;
    }

    @ExceptionHandler(EaiException.class)
    public ResponseEntity<EaiResponse<Void>> handleEaiException(EaiException exception) {
        EaiRequestHeader fallbackHeader = createFallbackHeader();

        EaiResponse<Void> response = eaiResponseFactory.error(
                fallbackHeader,
                exception.getResultCode(),
                exception.getMessage()
        );

        return ResponseEntity.ok(response);
    }

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<EaiResponse<Void>> handleValidationException(MethodArgumentNotValidException exception) {
        String message = exception.getBindingResult().getFieldErrors().stream()
                .map(this::formatFieldError)
                .collect(Collectors.joining(", "));

        EaiResponse<Void> response = eaiResponseFactory.error(
                createFallbackHeader(),
                EaiResultCode.INVALID_REQUEST,
                message
        );

        return ResponseEntity.ok(response);
    }

    @ExceptionHandler(Exception.class)
    public ResponseEntity<EaiResponse<Void>> handleUnexpectedException(Exception exception) {
        EaiResponse<Void> response = eaiResponseFactory.error(
                createFallbackHeader(),
                EaiResultCode.INTERNAL_ERROR,
                exception.getMessage()
        );

        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(response);
    }

    private EaiRequestHeader createFallbackHeader() {
        EaiRequestHeader fallbackHeader = new EaiRequestHeader();
        fallbackHeader.setTransactionId("UNKNOWN");
        fallbackHeader.setServiceCode("UNKNOWN");
        fallbackHeader.setSenderSystemCode("UNKNOWN");
        return fallbackHeader;
    }

    private String formatFieldError(FieldError fieldError) {
        return fieldError.getField() + ": " + fieldError.getDefaultMessage();
    }
}
