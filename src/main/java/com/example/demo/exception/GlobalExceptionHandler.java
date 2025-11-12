package com.example.demo.exception;

import com.example.demo.domain.ErrorResponse;
import com.example.demo.util.CorrelationIdContext;
import com.fasterxml.jackson.databind.exc.ValueInstantiationException;
import lombok.extern.slf4j.Slf4j;
import lombok.var;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

import javax.servlet.http.HttpServletRequest;

@Slf4j
@ControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(HttpMessageNotReadableException.class)
    public ResponseEntity<ErrorResponse> handleHttpMessageNotReadable(
            HttpMessageNotReadableException ex, HttpServletRequest request) {

        String errorMessage = extractUserFriendlyMessage(ex);

        log.warn("Erro de desserialização: {}", errorMessage);

        ErrorResponse error = new ErrorResponse(
                HttpStatus.BAD_REQUEST.value(),
                "Bad Request",
                errorMessage,
                request.getContextPath(),
                getCorrelationId()
        );

        return new ResponseEntity<>(error, HttpStatus.BAD_REQUEST);
    }

    @ExceptionHandler(IntegrationException.class)
    public ResponseEntity<ErrorResponse> handleIntegrationException(IntegrationException ex, HttpServletRequest request) {
        log.warn("Erro de negócio [{}]: {}", ex.getStatusCode(), ex.getMessage());

        ErrorResponse error = new ErrorResponse(
                ex.getHttpStatus().value(),
                ex.getHttpStatus().getReasonPhrase(),
                ex.getMessage(),
                request.getContextPath(),
                getCorrelationId()
        );

        return new ResponseEntity<>(error, ex.getHttpStatus());
    }

    @ExceptionHandler(Exception.class)
    public ResponseEntity<ErrorResponse> handleGenericException(Exception ex, HttpServletRequest request) {
        ErrorResponse response = new ErrorResponse(
                HttpStatus.INTERNAL_SERVER_ERROR.value(),
                "Internal Server Error",
                "An unexpected error occurred. Please try again later.",
                request.getContextPath(),
                getCorrelationId()
        );
        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(response);
    }

    private String getCorrelationId() {
        var id = CorrelationIdContext.getCorrelationId();
        return id != null ? id.toString() : "N/A";
    }

    private String extractUserFriendlyMessage(HttpMessageNotReadableException ex) {
        Throwable mostSpecificCause = ex.getMostSpecificCause();

        if (mostSpecificCause instanceof ValueInstantiationException) {
            // Erro da nossa validação do Email
            return mostSpecificCause.getMessage();
        }

        if (mostSpecificCause.getMessage().contains("Email")) {
            // Erro genérico relacionado ao Email
            return "Formato de email inválido";
        }

        // Erro genérico de JSON
        if (mostSpecificCause.getMessage().contains("JSON parse error")) {
            return "JSON mal formatado ou campos inválidos";
        }

        return "Request body inválido";
    }
}