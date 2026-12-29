package com.aijavatoolkit.exception;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.*;
import java.time.Instant;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.stream.Collectors;
@RestControllerAdvice
public class ApiExceptionHandler {
  @ExceptionHandler(MethodArgumentNotValidException.class)
  ResponseEntity<Map<String,Object>> validation(MethodArgumentNotValidException ex) {
    String msg = ex.getBindingResult().getFieldErrors().stream()
      .map(e -> e.getField() + ": " + e.getDefaultMessage()).collect(Collectors.joining("; "));
    return error(HttpStatus.BAD_REQUEST, msg);
  }
  @ExceptionHandler(IllegalStateException.class)
  ResponseEntity<Map<String,Object>> state(IllegalStateException ex) {
    return error(HttpStatus.SERVICE_UNAVAILABLE, ex.getMessage());
  }
  private ResponseEntity<Map<String,Object>> error(HttpStatus status, String message) {
    Map<String,Object> body = new LinkedHashMap<>();
    body.put("timestamp", Instant.now().toString()); body.put("status", status.value());
    body.put("error", status.getReasonPhrase()); body.put("message", message);
    return ResponseEntity.status(status).body(body);
  }
}
