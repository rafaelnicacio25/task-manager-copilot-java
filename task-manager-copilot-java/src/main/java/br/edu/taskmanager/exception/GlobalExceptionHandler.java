package br.edu.taskmanager.exception;
import java.time.Instant; import java.util.LinkedHashMap; import java.util.Map;
import org.springframework.http.*; import org.springframework.web.bind.MethodArgumentNotValidException; import org.springframework.web.bind.annotation.*;
import org.springframework.beans.TypeMismatchException;
import org.springframework.http.converter.HttpMessageNotReadableException;
@RestControllerAdvice
public class GlobalExceptionHandler {
 @ExceptionHandler(TaskNotFoundException.class)
 ResponseEntity<ApiError> notFound(TaskNotFoundException ex){return ResponseEntity.status(404).body(new ApiError(Instant.now(),404,ex.getMessage(),Map.of()));}
 @ExceptionHandler(MethodArgumentNotValidException.class)
 ResponseEntity<ApiError> invalid(MethodArgumentNotValidException ex){Map<String,String> errors=new LinkedHashMap<>();ex.getBindingResult().getFieldErrors().forEach(e->errors.putIfAbsent(e.getField(),e.getDefaultMessage()));return ResponseEntity.badRequest().body(new ApiError(Instant.now(),400,"Dados inválidos",errors));}
 @ExceptionHandler(TypeMismatchException.class)
 ResponseEntity<ApiError> invalidType(TypeMismatchException ex){return ResponseEntity.badRequest().body(new ApiError(Instant.now(),400,"Parâmetro inválido",Map.of()));}
 @ExceptionHandler(HttpMessageNotReadableException.class)
 ResponseEntity<ApiError> unreadable(HttpMessageNotReadableException ex){return ResponseEntity.badRequest().body(new ApiError(Instant.now(),400,"Dados inválidos",Map.of()));}
}
