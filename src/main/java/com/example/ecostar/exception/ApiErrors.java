package com.example.ecostar.exception;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.slf4j.MDC;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import jakarta.validation.ConstraintViolationException;
import java.util.Map;
import java.util.stream.Collectors;

@RestControllerAdvice
public class ApiErrors {
    private static final Logger log = LoggerFactory.getLogger(ApiErrors.class);

    private Map<String,Object> body(String code, String msg){
        String cid = MDC.get("cid"); // if you added the CorrelationFilter
        return cid == null
                ? Map.of("error", code, "message", msg)
                : Map.of("error", code, "message", msg, "correlationId", cid);
    }

    // 400 for bean validation on request body (@Valid DTO)
    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<Map<String,Object>> handleInvalidBody(MethodArgumentNotValidException ex){
        // collect field errors into a single friendly string
        String msg = ex.getBindingResult().getFieldErrors().stream()
                .map(fe -> fe.getField() + ": " + fe.getDefaultMessage())
                .collect(Collectors.joining("; "));
        log.warn("Validation failed: {}", msg, ex);  // <— log full stack at WARN
        return ResponseEntity.badRequest().body(body("BAD_REQUEST", msg));
    }

    // 400 for validation on query/path params
    @ExceptionHandler(ConstraintViolationException.class)
    public ResponseEntity<Map<String,Object>> handleConstraint(ConstraintViolationException ex){
        String msg = ex.getConstraintViolations().stream()
                .map(v -> v.getPropertyPath() + ": " + v.getMessage())
                .collect(Collectors.joining("; "));
        log.warn("Constraint violation: {}", msg, ex);
        return ResponseEntity.badRequest().body(body("BAD_REQUEST", msg));
    }

    // 404 example stays as-is
    @ExceptionHandler(NotFoundException.class)
    public ResponseEntity<Map<String,Object>> notFound(NotFoundException ex){
        log.info("Not found: {}", ex.getMessage());
        return ResponseEntity.status(404).body(body("NOT_FOUND", ex.getMessage()));
    }

    // 400 if you intentionally throw IllegalArgumentException in service
    @ExceptionHandler(IllegalArgumentException.class)
    public ResponseEntity<Map<String,Object>> badRequest(IllegalArgumentException ex){
        log.warn("Bad request: {}", ex.getMessage(), ex);
        return ResponseEntity.badRequest().body(body("BAD_REQUEST", ex.getMessage()));
    }

    // keep a last-resort 500 (log it!)
    @ExceptionHandler(Exception.class)
    public ResponseEntity<Map<String,Object>> serverError(Exception ex){
        log.error("Unhandled error", ex); // <— full stack in console
        return ResponseEntity.status(500).body(body("INTERNAL_ERROR", "unexpected server error"));
    }
}
