package org.example.Error;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.http.HttpServletRequest;
import org.example.Service.ProviderService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.util.HashMap;
import java.util.Map;

@RestControllerAdvice
public class AdviceController {

    private static final Logger log = LoggerFactory.getLogger(AdviceController.class);
    private HttpStatus getStatus(HttpServletRequest request) {
        final Integer code = (Integer) request.getAttribute(RequestDispatcher.ERROR_STATUS_CODE);
        final HttpStatus status = (code != null) ? HttpStatus.resolve(code) : null;
        return (status != null) ? status : HttpStatus.INTERNAL_SERVER_ERROR;
    }

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<AdviceErrorBody> handleValidationExceptions(
            HttpServletRequest request,
            MethodArgumentNotValidException ex) {

        Map<String, String> errors = new HashMap<>();
        ex.getBindingResult().getAllErrors().forEach((error) -> {
            String fieldName = ((FieldError) error).getField();
            String errorMessage = error.getDefaultMessage();
            errors.put(fieldName, errorMessage);
        });

        String message = "Ошибка валидации данных: " + errors.toString();
        final HttpStatus status = getStatus(request);
        return new ResponseEntity<>(new AdviceErrorBody(status.value(), message), status);
    }

    @ExceptionHandler(AlreadyExistsException.class)
    public ResponseEntity<AdviceErrorBody> handleAlreadyExistsException(
            HttpServletRequest request,
            AlreadyExistsException ex) {
        final HttpStatus status = getStatus(request);
        return new ResponseEntity<>(new AdviceErrorBody(status.value(), ex.getMessage()), status);
    }

    @ExceptionHandler(NotFoundException.class)
    public ResponseEntity<AdviceErrorBody> handleNotFoundException(
            HttpServletRequest request,
            NotFoundException ex) {
        final HttpStatus status = getStatus(request);
        return new ResponseEntity<>(new AdviceErrorBody(status.value(), ex.getMessage()), status);
    }

    @ExceptionHandler(IllegalStateException.class)
    public ResponseEntity<AdviceErrorBody> handleIllegalStateException(
            HttpServletRequest request,
            IllegalStateException ex) {
        final HttpStatus status = HttpStatus.CONFLICT;
        return new ResponseEntity<>(new AdviceErrorBody(status.value(), ex.getMessage()), status);
    }

    @ExceptionHandler(Exception.class)
    public ResponseEntity<AdviceErrorBody> handleAnyException(
            HttpServletRequest request,
            Exception ex) {

        ex.printStackTrace();
        log.error("Необработанное исключение: {}", ex.getMessage(), ex);
        final HttpStatus status = getStatus(request);
        String message = "Произошла внутренняя ошибка сервера. Пожалуйста, попробуйте позже.";

        return new ResponseEntity<>(new AdviceErrorBody(status.value(), message), status);
    }
}
